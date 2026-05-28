package com.recipe.entity;

import java.io.Serializable;

public class Recipe implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long recipeId;
    private String recipeName;
    private String ingredients;
    private String instructions;
    private String difficultyLevel;

    public Recipe() {
    }

    public Recipe(String recipeName, String ingredients, String instructions, String difficultyLevel) {
        this.recipeName = recipeName;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.difficultyLevel = difficultyLevel;
    }

    public Long getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(Long recipeId) {
        this.recipeId = recipeId;
    }

    public String getRecipeName() {
        return recipeName;
    }

    public void setRecipeName(String recipeName) {
        this.recipeName = recipeName;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    @Override
    public String toString() {
        return "Recipe{" +
                "recipeId=" + recipeId +
                ", recipeName='" + recipeName + '\'' +
                ", ingredients='" + ingredients + '\'' +
                ", instructions='" + instructions + '\'' +
                ", difficultyLevel='" + difficultyLevel + '\'' +
                '}';
    }
}
