package com.example.recipeapp.controller;

import com.example.recipeapp.dto.Recipes;
import com.example.recipeapp.service.RecipeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {
    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public ResponseEntity<List<Recipes>> findAllRecipes() {
        List<Recipes> recipes = recipeService.findAllRecipes();
        return ResponseEntity.ok(recipes);
    }
}
