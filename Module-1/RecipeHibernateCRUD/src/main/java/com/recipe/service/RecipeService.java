package com.recipe.service;

import com.recipe.entity.Recipe;
import java.util.List;

public interface RecipeService {
    void addRecipe(Recipe recipe);

    Recipe findRecipeById(Long recipeId);

    List<Recipe> findAllRecipes();

    void updateRecipe(Recipe recipe);

    void deleteRecipe(Long recipeId);

    void displayRecipeDetails(Recipe recipe);

    void displayAllRecipes(List<Recipe> recipes);
}
