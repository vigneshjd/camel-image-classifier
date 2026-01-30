package com.example.imageclassifier.processor;

import ai.djl.modality.Classifications;
import org.apache.camel.Exchange;

import java.util.List;

/**
 * Bean to format DJL Classifications object into a text report.
 */
public class ClassificationsFormatter {

    public String format(Classifications classifications, Exchange exchange) {
        StringBuilder sb = new StringBuilder();
        String fileName = exchange.getIn().getHeader("CamelFileName", String.class);
        
        sb.append("Image: ").append(fileName).append('\n');
        
        List<Classifications.Classification> topK = classifications.topK(5);
        
        if (!topK.isEmpty()) {
            Classifications.Classification top = topK.get(0);
            sb.append("Top Prediction: ").append(top.getClassName())
              .append(" (Confidence: ").append(String.format("%.2f%%", top.getProbability() * 100))
              .append(")\n\n");
        }
        
        sb.append("Top 5 predictions:\n");
        for (int i = 0; i < topK.size(); i++) {
            Classifications.Classification c = topK.get(i);
            sb.append(String.format("%d. %s: %.2f%%\n", 
                i + 1, c.getClassName(), c.getProbability() * 100));
        }
        
        return sb.toString();
    }
}
