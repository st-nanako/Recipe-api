package com.example.recipeapp.dto;

import lombok.Data;

import java.time.LocalDate;
@Data
public class Recipes {
    private long id;
    private long userId;
    private long categoryId;
    private String name;
    private String description;
    private String memo;
    private String imagePath;
    private LocalDate createdAt;
    private LocalDate updatedAt;
}
