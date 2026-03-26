package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.service.ComparisonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class ComparisonController {
    private final ComparisonService comparisonService;

    @GetMapping("/compare/{userId}")
    public void runComparison(@PathVariable String userId) {
        comparisonService.compareMethods(userId);
    }
}
