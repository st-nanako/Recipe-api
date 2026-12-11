package com.example.recipeapp.dto;

import lombok.Data;

@Data
public class RecipeSteps {
    private long id;
    private long recipeId;
    private int stepOrder;
    private String description;
    private String imagePath;
}
