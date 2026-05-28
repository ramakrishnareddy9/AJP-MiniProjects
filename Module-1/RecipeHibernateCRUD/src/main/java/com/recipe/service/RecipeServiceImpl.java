package com.recipe.service;

import com.recipe.dao.RecipeDAO;
import com.recipe.entity.Recipe;

import java.util.List;

public class RecipeServiceImpl implements RecipeService {
    private final RecipeDAO recipeDAO;

    public RecipeServiceImpl(RecipeDAO recipeDAO) {
        this.recipeDAO = recipeDAO;
    }

    @Override
    public void addRecipe(Recipe recipe) {
        validateRecipe(recipe);
        recipeDAO.addRecipe(recipe);
    }

    @Override
    public Recipe findRecipeById(Long recipeId) {
        if (recipeId == null || recipeId <= 0) {
            throw new IllegalArgumentException("Recipe ID must be a positive number");
        }
        return recipeDAO.getRecipeById(recipeId);
    }

    @Override
    public List<Recipe> findAllRecipes() {
        return recipeDAO.getAllRecipes();
    }

    @Override
    public void updateRecipe(Recipe recipe) {
        validateRecipe(recipe);
        if (recipe.getRecipeId() == null) {
            throw new IllegalArgumentException("Recipe ID is required for update operation");
        }
        recipeDAO.updateRecipe(recipe);
    }

    @Override
    public void deleteRecipe(Long recipeId) {
        if (recipeId == null || recipeId <= 0) {
            throw new IllegalArgumentException("Recipe ID must be a positive number");
        }
        recipeDAO.deleteRecipe(recipeId);
    }

    @Override
    public void displayRecipeDetails(Recipe recipe) {
        if (recipe == null) {
            System.out.println("No recipe found.");
            return;
        }
        System.out.println("\n========== Recipe Details ==========");
        System.out.println("Recipe ID       : " + recipe.getRecipeId());
        System.out.println("Recipe Name     : " + recipe.getRecipeName());
        System.out.println("Difficulty Level: " + recipe.getDifficultyLevel());
        System.out.println("Ingredients     : " + recipe.getIngredients());
        System.out.println("Instructions    : " + recipe.getInstructions());
        System.out.println("===================================\n");
    }

    @Override
    public void displayAllRecipes(List<Recipe> recipes) {
        if (recipes == null || recipes.isEmpty()) {
            System.out.println("No recipes found in the database.");
            return;
        }

        System.out.println(
                "\n========================================================================================================");
        System.out.printf("%-10s %-30s %-20s %-40s%n", "ID", "Recipe Name", "Difficulty Level",
                "Ingredients (Preview)");
        System.out.println(
                "========================================================================================================");

        for (Recipe recipe : recipes) {
            String ingredientsPreview = recipe.getIngredients().length() > 40
                    ? recipe.getIngredients().substring(0, 37) + "..."
                    : recipe.getIngredients();
            System.out.printf("%-10d %-30s %-20s %-40s%n",
                    recipe.getRecipeId(),
                    recipe.getRecipeName(),
                    recipe.getDifficultyLevel(),
                    ingredientsPreview);
        }
        System.out.println(
                "========================================================================================================");
        System.out.println("Total Recipes: " + recipes.size() + "\n");
    }

    private void validateRecipe(Recipe recipe) {
        if (recipe == null) {
            throw new IllegalArgumentException("Recipe cannot be null");
        }
        if (recipe.getRecipeName() == null || recipe.getRecipeName().trim().isEmpty()) {
            throw new IllegalArgumentException("Recipe name is required");
        }
        if (recipe.getIngredients() == null || recipe.getIngredients().trim().isEmpty()) {
            throw new IllegalArgumentException("Ingredients are required");
        }
        if (recipe.getInstructions() == null || recipe.getInstructions().trim().isEmpty()) {
            throw new IllegalArgumentException("Instructions are required");
        }
        if (recipe.getDifficultyLevel() == null || recipe.getDifficultyLevel().trim().isEmpty()) {
            throw new IllegalArgumentException("Difficulty level is required");
        }
    }
}
