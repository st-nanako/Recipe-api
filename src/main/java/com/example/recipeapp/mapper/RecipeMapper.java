package com.example.recipeapp.mapper;

import com.example.recipeapp.dto.Recipes;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RecipeMapper {
    // 全件取得
    @Select("SELECT * FROM recipes ORDER BY created_at")
    List<Recipes> FindAllRecipes();
}
