package com.example.recipeapp.dto;

import lombok.Data;

@Data
public class RecipeIngredients {
    private long id;
    private long recipeId;
    private long ingredientId;
    private String amount;
}
