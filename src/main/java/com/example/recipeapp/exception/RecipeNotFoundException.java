package com.example.recipeapp.exception.handler;

public class RecipeNotFoundException extends RuntimeException {
  public RecipeNotFoundException(String message) {
    super(message);
  }
}
