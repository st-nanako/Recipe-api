package com.example.recipeapp.repository;

import com.example.recipeapp.dto.RecipeIngredients;
import com.example.recipeapp.dto.RecipeSteps;
import com.example.recipeapp.dto.Recipes;
import com.example.recipeapp.dto.Tag;
import com.example.recipeapp.mapper.RecipeMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RecipeRepository {
    private final RecipeMapper recipeMapper;

    public RecipeRepository(RecipeMapper recipeMapper) {
        this.recipeMapper = recipeMapper;
    }

    // 全件取得
    public List<Recipes> findAllRecipes() {
        return recipeMapper.findAllRecipes();
    }
    // 特定のレシピの取得
    public Recipes findRecipesByRecipeId(long recipeId) {
        return recipeMapper.findRecipesByRecipeId(recipeId);
    }

    // 特定のレシピのタグ全件取得
    public List<Tag> findRecipeTags(long recipeId) {
        return recipeMapper.findRecipeTags(recipeId);
    }

    // 特定レシピの材料と分量全件取得
    public List<RecipeIngredients> findRecipeIngredients(long recipeId) {
        System.out.println(recipeMapper.findRecipeIngredients(recipeId));
        return recipeMapper.findRecipeIngredients(recipeId);
    }

    // 特定レシピの手順の全件取得
    public List<RecipeSteps> findRecipeSteps(long recipeId) {
        return recipeMapper.findRecipeSteps(recipeId);
    }
}
