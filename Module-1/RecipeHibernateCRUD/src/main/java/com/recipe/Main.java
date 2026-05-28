package com.recipe;

import com.recipe.dao.RecipeDAO;
import com.recipe.dao.RecipeDAOImpl;
import com.recipe.entity.Recipe;
import com.recipe.service.RecipeService;
import com.recipe.service.RecipeServiceImpl;
import com.recipe.util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final RecipeService recipeService;
    private static final Scanner scanner = new Scanner(System.in);

    static {
        RecipeDAO recipeDAO = new RecipeDAOImpl();
        recipeService = new RecipeServiceImpl(recipeDAO);
    }

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   Recipe Management System - Hibernate   ");
        System.out.println("===========================================\n");

        try {
            boolean running = true;
            while (running) {
                displayMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case 1:
                        addNewRecipe();
                        break;
                    case 2:
                        displayAllRecipes();
                        break;
                    case 3:
                        searchRecipeById();
                        break;
                    case 4:
                        updateExistingRecipe();
                        break;
                    case 5:
                        deleteRecipeById();
                        break;
                    case 6:
                        running = false;
                        System.out.println("\nThank you for using Recipe Management System!");
                        break;
                    default:
                        System.out.println("\nInvalid choice! Please select a valid option.\n");
                }
            }
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
            HibernateUtil.shutdown();
        }
    }

    private static void displayMenu() {
        System.out.println("========== MENU ==========");
        System.out.println("1. Add New Recipe");
        System.out.println("2. Display All Recipes");
        System.out.println("3. Search Recipe by ID");
        System.out.println("4. Update Recipe");
        System.out.println("5. Delete Recipe");
        System.out.println("6. Exit");
        System.out.println("==========================");
    }

    private static void addNewRecipe() {
        System.out.println("\n--- Add New Recipe ---");

        try {
            String recipeName = getStringInput("Enter recipe name: ");
            String ingredients = getStringInput("Enter ingredients (comma-separated): ");
            String instructions = getStringInput("Enter cooking instructions: ");
            String difficultyLevel = getDifficultyLevel();

            Recipe recipe = new Recipe(recipeName, ingredients, instructions, difficultyLevel);
            recipeService.addRecipe(recipe);

            System.out.println("\n✓ Recipe added successfully!\n");
        } catch (Exception e) {
            System.err.println("Error adding recipe: " + e.getMessage() + "\n");
        }
    }

    private static void displayAllRecipes() {
        System.out.println("\n--- All Recipes ---");

        try {
            List<Recipe> recipes = recipeService.findAllRecipes();
            recipeService.displayAllRecipes(recipes);
        } catch (Exception e) {
            System.err.println("Error retrieving recipes: " + e.getMessage() + "\n");
        }
    }

    private static void searchRecipeById() {
        System.out.println("\n--- Search Recipe by ID ---");

        try {
            Long recipeId = getLongInput("Enter recipe ID: ");
            Recipe recipe = recipeService.findRecipeById(recipeId);
            recipeService.displayRecipeDetails(recipe);
        } catch (Exception e) {
            System.err.println("Error searching recipe: " + e.getMessage() + "\n");
        }
    }

    private static void updateExistingRecipe() {
        System.out.println("\n--- Update Recipe ---");

        try {
            Long recipeId = getLongInput("Enter recipe ID to update: ");
            Recipe existingRecipe = recipeService.findRecipeById(recipeId);

            if (existingRecipe == null) {
                System.out.println("Recipe not found with ID: " + recipeId + "\n");
                return;
            }

            System.out.println("\nCurrent Recipe Details:");
            recipeService.displayRecipeDetails(existingRecipe);

            System.out.println("Enter new details (press Enter to keep existing value):");

            String recipeName = getStringInputOptional(
                    "Enter new recipe name [" + existingRecipe.getRecipeName() + "]: ");
            if (!recipeName.isEmpty()) {
                existingRecipe.setRecipeName(recipeName);
            }

            String ingredients = getStringInputOptional(
                    "Enter new ingredients [" + existingRecipe.getIngredients() + "]: ");
            if (!ingredients.isEmpty()) {
                existingRecipe.setIngredients(ingredients);
            }

            String instructions = getStringInputOptional(
                    "Enter new instructions [" + existingRecipe.getInstructions() + "]: ");
            if (!instructions.isEmpty()) {
                existingRecipe.setInstructions(instructions);
            }

            System.out.println("Current difficulty level: " + existingRecipe.getDifficultyLevel());
            System.out.println("Do you want to change difficulty level? (y/n): ");
            String changeDifficulty = scanner.nextLine().trim();
            if (changeDifficulty.equalsIgnoreCase("y")) {
                String difficultyLevel = getDifficultyLevel();
                existingRecipe.setDifficultyLevel(difficultyLevel);
            }

            recipeService.updateRecipe(existingRecipe);
            System.out.println("\n✓ Recipe updated successfully!\n");
        } catch (Exception e) {
            System.err.println("Error updating recipe: " + e.getMessage() + "\n");
        }
    }

    private static void deleteRecipeById() {
        System.out.println("\n--- Delete Recipe ---");

        try {
            Long recipeId = getLongInput("Enter recipe ID to delete: ");
            Recipe recipe = recipeService.findRecipeById(recipeId);

            if (recipe == null) {
                System.out.println("Recipe not found with ID: " + recipeId + "\n");
                return;
            }

            recipeService.displayRecipeDetails(recipe);
            System.out.print("Are you sure you want to delete this recipe? (y/n): ");
            String confirmation = scanner.nextLine().trim();

            if (confirmation.equalsIgnoreCase("y")) {
                recipeService.deleteRecipe(recipeId);
                System.out.println("\n✓ Recipe deleted successfully!\n");
            } else {
                System.out.println("\nDeletion cancelled.\n");
            }
        } catch (Exception e) {
            System.err.println("Error deleting recipe: " + e.getMessage() + "\n");
        }
    }

    private static String getDifficultyLevel() {
        System.out.println("Select difficulty level:");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");
        System.out.println("4. Expert");

        int choice = getIntInput("Enter choice (1-4): ");
        switch (choice) {
            case 1:
                return "Easy";
            case 2:
                return "Medium";
            case 3:
                return "Hard";
            case 4:
                return "Expert";
            default:
                System.out.println("Invalid choice! Defaulting to Medium.");
                return "Medium";
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        while (input.isEmpty()) {
            System.out.print("Input cannot be empty. " + prompt);
            input = scanner.nextLine().trim();
        }
        return input;
    }

    private static String getStringInputOptional(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    private static Long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
}
