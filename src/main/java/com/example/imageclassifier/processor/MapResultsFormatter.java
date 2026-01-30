package com.example.imageclassifier.processor;

import org.apache.camel.Exchange;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Bean to format Map-based classification results into a text report.
 * Handles HashMap output from MXNet models.
 */
public class MapResultsFormatter {

    public String format(Map<String, Float> results, Exchange exchange) {
        StringBuilder sb = new StringBuilder();
        String fileName = exchange.getIn().getHeader("CamelFileName", String.class);
        
        sb.append("Image: ").append(fileName).append('\n');
        
        // Convert to sorted list by probability (descending)
        List<Map.Entry<String, Float>> sortedResults = new ArrayList<>(results.entrySet());
        sortedResults.sort((a, b) -> Float.compare(b.getValue(), a.getValue()));
        
        // Get top 5
        List<Map.Entry<String, Float>> top5 = 
            sortedResults.subList(0, Math.min(5, sortedResults.size()));
        
        if (!top5.isEmpty()) {
            Map.Entry<String, Float> topEntry = top5.get(0);
            sb.append("Top Prediction: ").append(topEntry.getKey())
              .append(" (Confidence: ").append(String.format("%.2f%%", topEntry.getValue() * 100))
              .append(")\n\n");
        }
        
        sb.append("Top 5 predictions:\n");
        for (int i = 0; i < top5.size(); i++) {
            Map.Entry<String, Float> entry = top5.get(i);
            sb.append(String.format("%d. %s: %.2f%%\n", 
                i + 1, entry.getKey(), entry.getValue() * 100));
        }
        
        return sb.toString();
    }
}
