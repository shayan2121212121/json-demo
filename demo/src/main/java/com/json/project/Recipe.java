package com.json.project;

import java.util.List;

public class Recipe {
    private String recipeId;
    private String title;
    private List<String> ingredients;
    private List<String> instructions;

    public Recipe() {}
    public Recipe(String recipeId, String title, List<String> ingredients, List<String> instructions) {
        this.recipeId = recipeId;
        this.title = title;
        this.ingredients = ingredients;
        this.instructions = instructions;
    }
    // Getters & Setters
    public String getRecipeId() { return recipeId; }
    public void setRecipeId(String recipeId) { this.recipeId = recipeId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<String> getIngredients() { return ingredients; }
    public void setIngredients(List<String> ingredients) { this.ingredients = ingredients; }

    public List<String> getInstructions() { return instructions; }
    public void setInstructions(List<String> instructions) { this.instructions = instructions; }
}