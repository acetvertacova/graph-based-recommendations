package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.node.Furniture;
import org.example.repository.FurnitureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FurnitureService {
    private final FurnitureRepository furnitureRepository;

    public List<Furniture> getRecommendationsByContent(String userId) {
        List<Furniture> recommendations = furnitureRepository.getContentBasedRecommendations(userId, 5);

        if (recommendations.isEmpty()) {
            System.out.println("User " + userId + " has no history.");
        }

        return recommendations;
    }

    public List<Furniture> getRecommendationsByUser(String userId){
        List<Furniture> recommendations = furnitureRepository.getUserBasedRecommendations(userId, 5);

        if (recommendations.isEmpty()) {
            System.out.println("User " + userId + " has no history.");
        }

        return recommendations;
    }

    public List<Furniture> getGdsRecs(String userId){
        List<Furniture> rec = furnitureRepository.getGdsRecommendations(userId, 5);

        return rec;
    }
}
