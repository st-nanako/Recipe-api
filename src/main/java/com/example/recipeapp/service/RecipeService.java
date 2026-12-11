package com.example.recipeapp.service;

import com.example.recipeapp.dto.RecipeIngredients;
import com.example.recipeapp.dto.RecipeSteps;
import com.example.recipeapp.dto.Recipes;
import com.example.recipeapp.dto.Tag;
import com.example.recipeapp.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {
    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    // レシピの全件取得
    public List<Recipes> findAllRecipes() {
        return recipeRepository.findAllRecipes();
    }
    // 特定のレシピの取得
    public Recipes findRecipesByRecipeId(long recipeId) {
        return recipeRepository.findRecipesByRecipeId(recipeId);
    }

    // 特定のレシピのタグ全件取得
    public List<Tag> findRecipeTags(long recipeId) {
        return recipeRepository.findRecipeTags(recipeId);
    }

    // 特定レシピの材料と分量全件取得
    public List<RecipeIngredients> findRecipeIngredients(long recipeId) {
        return recipeRepository.findRecipeIngredients(recipeId);
    }

    // 特定レシピの手順の全件取得
    public List<RecipeSteps> findRecipeSteps(long recipeId) {
        return recipeRepository.findRecipeSteps(recipeId);
    }
}
