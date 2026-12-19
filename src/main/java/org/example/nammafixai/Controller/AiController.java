
package org.example.nammafixai.Controller;

import org.example.nammafixai.Service.AiCategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AiController {

    private final AiCategoryService aiCategoryService;

    public AiController(AiCategoryService aiCategoryService) {
        this.aiCategoryService = aiCategoryService;
    }

    // CATEGORY DETECTION
    @PostMapping("/detect-category")
    public Map<String, String> detectCategory(
            @RequestBody Map<String, String> request) {

        String description = request.get("description");

        String category =
                aiCategoryService.detectCategory(description);

        return Map.of("category", category);
    }

    // PRIORITY DETECTION
    @PostMapping("/detect-priority")
    public Map<String, String> detectPriority(
            @RequestBody Map<String, String> request) {

        String description = request.get("description");

        String priority =
                aiCategoryService.detectPriority(description);

        return Map.of("priority", priority);
    }
}
