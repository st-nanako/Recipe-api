package com.example.recipeapp.service;

import com.example.recipeapp.dto.Recipes;
import com.example.recipeapp.repository.RecipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {
    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    public List<Recipes> findAllRecipes() {
        return recipeRepository.findAllRecipes();
    }

}
