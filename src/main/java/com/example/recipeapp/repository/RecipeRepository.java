package com.example.recipeapp.repository;

import com.example.recipeapp.dto.Recipes;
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
        return recipeMapper.FindAllRecipes();
    }
}
