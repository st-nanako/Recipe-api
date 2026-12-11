package com.example.recipeapp.controller;

import com.example.recipeapp.dto.RecipeIngredients;
import com.example.recipeapp.dto.RecipeSteps;
import com.example.recipeapp.dto.Recipes;
import com.example.recipeapp.dto.Tag;
import com.example.recipeapp.service.RecipeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
    // レシピ全件取得
    @GetMapping
    public ResponseEntity<List<Recipes>> findAllRecipes() {
        List<Recipes> recipes = recipeService.findAllRecipes();
        return ResponseEntity.ok(recipes);
    }
    // 特定のレシピを取得
    @GetMapping("/{recipeId}")
    public ResponseEntity<Recipes> findAllRecipesByRecipeId(@PathVariable long recipeId) {
        Recipes recipes = recipeService.findRecipesByRecipeId(recipeId);
        return ResponseEntity.ok(recipes);
    }

    // 特定のレシピのタグ全件取得
    @GetMapping("/{recipeId}/tagList")
    public ResponseEntity<List<Tag>> findRecipeTags(@PathVariable long recipeId) {
        List<Tag> tags = recipeService.findRecipeTags(recipeId);
        return ResponseEntity.ok(tags);
    }

    // 特定のレシピの材料と分量全件取得
    @GetMapping("/{recipeId}/RecipeIngredients")
    public ResponseEntity<List<RecipeIngredients>> findRecipeIngredients(@PathVariable long recipeId) {
        List<RecipeIngredients> recipeIngredients = recipeService.findRecipeIngredients(recipeId);
        return ResponseEntity.ok(recipeIngredients);
    }

    // 特定のレシピの手順の全件取得
    @GetMapping("/{recipeId}/RecipeSteps")
    public ResponseEntity<List<RecipeSteps>> findRecipeSteps(@PathVariable long recipeId) {
        List<RecipeSteps> recipeSteps = recipeService.findRecipeSteps(recipeId);
        return ResponseEntity.ok(recipeSteps);
    }
}
