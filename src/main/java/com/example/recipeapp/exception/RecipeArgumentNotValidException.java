package com.example.recipeapp.exception;

public class RecipeArgumentNotValidException extends RuntimeException {
    public RecipeArgumentNotValidException(String message) {
        super(message);
    }
}
