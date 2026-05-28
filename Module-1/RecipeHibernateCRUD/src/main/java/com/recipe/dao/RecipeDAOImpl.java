package com.recipe.dao;

import com.recipe.entity.Recipe;
import com.recipe.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class RecipeDAOImpl implements RecipeDAO {

    @Override
    public void addRecipe(Recipe recipe) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(recipe);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error adding recipe: " + e.getMessage(), e);
        }
    }

    @Override
    public Recipe getRecipeById(Long recipeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Recipe.class, recipeId);
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving recipe: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Recipe> getAllRecipes() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Recipe> query = session.createQuery("FROM Recipe", Recipe.class);
            return query.list();
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving all recipes: " + e.getMessage(), e);
        }
    }

    @Override
    public void updateRecipe(Recipe recipe) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(recipe);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error updating recipe: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteRecipe(Long recipeId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Recipe recipe = session.get(Recipe.class, recipeId);
            if (recipe != null) {
                session.delete(recipe);
                transaction.commit();
            } else {
                throw new RuntimeException("Recipe not found with ID: " + recipeId);
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Error deleting recipe: " + e.getMessage(), e);
        }
    }
}
