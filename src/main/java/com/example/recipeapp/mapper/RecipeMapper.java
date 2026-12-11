package com.example.recipeapp.mapper;

import com.example.recipeapp.dto.RecipeIngredients;
import com.example.recipeapp.dto.RecipeSteps;
import com.example.recipeapp.dto.Recipes;
import com.example.recipeapp.dto.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RecipeMapper {
    // レシピ全件取得
    @Select("SELECT * FROM recipes ORDER BY created_at")
    List<Recipes> findAllRecipes();
    // 特定のレシピ取得
    @Select("SELECT * FROM recipes WHERE id = #{recipeId}")
    Recipes findRecipesByRecipeId(long recipeId);
    // 特定のレシピのタグ全件取得
    @Select("""
            SELECT t.id,t.name,t.created_at  FROM recipe_tags AS rt INNER JOIN tags AS t ON rt.tag_id = t.id
                           WHERE rt.recipe_id = #{recipeId}
            
            """)
    List<Tag> findRecipeTags(long recipeId);
    // 特定レシピの材料と分量全件取得
    @Select("SELECT * FROM recipe_ingredients WHERE recipe_id = #{recipeId}")
    List<RecipeIngredients> findRecipeIngredients(long recipeId);
    // 特定レシピの手順の全件取得
    @Select("SELECT * FROM recipe_steps WHERE recipe_id = #{recipeId}")
    List<RecipeSteps> findRecipeSteps(long recipeId);
}
