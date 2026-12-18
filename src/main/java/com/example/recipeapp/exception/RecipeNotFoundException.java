package com.example.recipeapp.exception;

public class RecipeNotFoundException extends RuntimeException {
    public RecipeNotFoundException(long id) {
        super("指定されたIDのレシピが見つかりません"+id);
    }
}
