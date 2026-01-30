package com.example.imageclassifier.routes;

import com.example.imageclassifier.processor.ClassificationsFormatter;
import com.example.imageclassifier.processor.FallbackFormatter;
import com.example.imageclassifier.processor.MapResultsFormatter;
import org.apache.camel.builder.RouteBuilder;

import java.io.File;
import java.nio.file.Files;

/**
 * Apache Camel routes for image embedding extraction.
 */
public class ImageClassificationRoutes extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        // Route to process JPEG images from input folder
        from("file:data/input?include=.*\\.(jpg|jpeg|JPG|JPEG)&noop=false&move=../classified/${date:now:yyyyMMdd-HHmmss}-${file:name}")
                .routeId("image-classification-route")
                .log("Processing image: ${file:name}")

                // Read file into bytes so the DJL component can create an Image internally.
                .process(exchange -> {
                    File imageFile = exchange.getIn().getBody(File.class);
                    exchange.getIn().setBody(Files.readAllBytes(imageFile.toPath()));
                })

                // Run inference via Camel DJL component.
                // The Camel DJL component supports a limited set of DJL Applications.
                // We use the image_classification endpoint since it's supported.
                .to("djl:cv/image_classification?artifactId=ai.djl.mxnet:resnet:0.0.1")

                // Convert output to a text report using Camel choice/bean components.
                // Route to different formatters based on the body type.
                .choice()
                    .when(body().isInstanceOf(ai.djl.modality.Classifications.class))
                        .bean(new ClassificationsFormatter(), "format")
                    .when(body().isInstanceOf(java.util.Map.class))
                        .bean(new MapResultsFormatter(), "format")
                    .otherwise()
                        .bean(new FallbackFormatter(), "format")
                .end()

                .log("Inference done for ${file:name}")

                // Write results to output folder
                .to("file:data/output?fileName=${date:now:yyyyMMdd-HHmmss}-${file:name.noext}.txt")
                .log("Results saved to output folder");
    }
}