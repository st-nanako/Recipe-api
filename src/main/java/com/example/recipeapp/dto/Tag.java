package com.example.recipeapp.dto;

import lombok.Data;

import java.time.LocalDate;
@Data
public class Tag {
    private long id;
    private String name;
    private LocalDate createdAt;
}
