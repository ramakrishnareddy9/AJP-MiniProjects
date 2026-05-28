package com.recipe.dao;

import com.recipe.entity.Recipe;
import java.util.List;

public interface RecipeDAO {
    void addRecipe(Recipe recipe);

    Recipe getRecipeById(Long recipeId);

    List<Recipe> getAllRecipes();

    void updateRecipe(Recipe recipe);

    void deleteRecipe(Long recipeId);
}
