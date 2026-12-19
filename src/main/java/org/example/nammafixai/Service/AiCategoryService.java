
package org.example.nammafixai.Service;

import org.springframework.stereotype.Service;
import java.util.Locale;

@Service
public class AiCategoryService {

    // 1. CATEGORY DETECTION
    public String detectCategory(String description) {

        if (description == null || description.isBlank()) {
            return "OTHER";
        }

        String text = description.toLowerCase(Locale.ROOT);

        if (text.contains("pothole") ||
                text.contains("road damage") ||
                text.contains("broken road") ||
                text.contains("road") ||
                text.contains("street damage")) {
            return "ROAD_POTHOLE";
        }

        if (text.contains("garbage") ||
                text.contains("waste") ||
                text.contains("dustbin") ||
                text.contains("rubbish") ||
                text.contains("trash")) {
            return "WASTE";
        }

        if (text.contains("water") ||
                text.contains("pipe leakage")) {
            return "WATER";
        }

        if (text.contains("street light") ||
                text.contains("streetlight") ||
                text.contains("lamp") ||
                text.contains("light not working")) {
            return "STREET_LIGHT";
        }

        if (text.contains("drainage") ||
                text.contains("drain") ||
                text.contains("sewage") ||
                text.contains("blocked sewer")) {
            return "DRAINAGE";
        }

        return "OTHER";
    }

    // 2. PRIORITY DETECTION
    public String detectPriority(String description) {

        if (description == null || description.isBlank()) {
            return "NORMAL";
        }

        String text = description.toLowerCase(Locale.ROOT);

        if (text.contains("emergency") ||
                text.contains("life threatening") ||
                text.contains("dangerous") ||
                text.contains("accident") ||
                text.contains("flood") ||
                text.contains("burst pipe")) {

            return "URGENT";
        }

        if (text.contains("major") ||
                text.contains("severe") ||
                text.contains("serious") ||
                text.contains("large damage") ||
                text.contains("overflow")) {

            return "HIGH";
        }

        return "NORMAL";
    }
}
