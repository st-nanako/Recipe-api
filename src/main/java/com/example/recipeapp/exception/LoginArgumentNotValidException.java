package com.example.recipeapp.exception.handler;

public class LoginArgumentNotValidException extends RuntimeException {
  public LoginArgumentNotValidException(String message) {
    super(message);
  }
}
