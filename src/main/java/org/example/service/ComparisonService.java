package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.node.Furniture;
import org.example.repository.FurnitureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComparisonService {

    private final FurnitureRepository furnitureRepository;

    public void compareMethods(String userId) {
        long startClassic = System.nanoTime();
        List<Furniture> classicResult = furnitureRepository.getUserBasedRecommendations(userId, 5);
        long endClassic = System.nanoTime();
        long classicTime = (endClassic - startClassic) / 1_000_000;

        long startGds = System.nanoTime();
        List<Furniture> gdsResult = furnitureRepository.getGdsRecommendations(userId, 5);
        long endGds = System.nanoTime();
        long gdsTime = (endGds - startGds) / 1_000_000;

        System.out.println("Classic Cypher Time: " + classicTime + " ms");
        System.out.println("GDS Plugin Time: " + gdsTime + " ms");
        System.out.println("Difference: " + (double)classicTime / gdsTime + "x");
    }
}
