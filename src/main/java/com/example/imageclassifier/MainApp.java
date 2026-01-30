package com.example.imageclassifier;

import com.example.imageclassifier.routes.ImageClassificationRoutes;
import org.apache.camel.main.Main;

public class MainApp {

    public static void main(String[] args) throws Exception {
        System.out.println("=================================================");
        System.out.println("Image Classification with Apache Camel and DJL");
        System.out.println("=================================================");

        // Create and configure Camel Main
        Main main = new Main();

        // Add routes
        main.configure().addRoutesBuilder(new ImageClassificationRoutes());

        // Start Camel
        System.out.println("\nStarting Apache Camel...");
        System.out.println("Watching folder: data/input");
        System.out.println("Output folder: data/output");
        System.out.println("Press Ctrl+C to stop\n");

        main.run();
    }
}