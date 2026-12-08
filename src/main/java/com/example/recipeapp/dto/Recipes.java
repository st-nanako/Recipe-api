package com.example.recipeapp.dto;

import lombok.Data;

import java.time.LocalDate;
@Data
public class Recipes {
    private long id;
    private long user_id;
    private long category_id;
    private String name;
    private String description;
    private String memo;
    private String image_path;
    private LocalDate created_at;
    private LocalDate updated_at;
}
