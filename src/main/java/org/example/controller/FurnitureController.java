package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.node.Furniture;
import org.example.service.FurnitureService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recs")
@RequiredArgsConstructor
public class FurnitureController {
    private final FurnitureService furnitureService;

    @GetMapping("/content/{userId}")
    public List<Furniture> getContentRecs(@PathVariable String userId) {
        return furnitureService.getRecommendationsByContent(userId);
    }

    @GetMapping("/user/{userId}")
    public List<Furniture> getUserBased(@PathVariable String userId) {
        return furnitureService.getRecommendationsByUser(userId);
    }

    @GetMapping("/gds/{userId}")
    public List<Furniture> getGrsRec(@PathVariable String userId) {
        return furnitureService.getGdsRecs(userId);
    }
}
