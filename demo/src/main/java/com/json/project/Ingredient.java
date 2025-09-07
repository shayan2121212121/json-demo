package com.json.project;

public class Ingredient {
    private String ingredientName;
    private Integer ingredientQty; // optional (nullable)

    public Ingredient() {}
    public Ingredient(String ingredientName, Integer ingredientQty) {
        this.ingredientName = ingredientName;
        this.ingredientQty = ingredientQty;
    }
    // Getters & Setters
    public String getIngredientName() { return ingredientName; }
    public void setIngredientName(String ingredientName) { this.ingredientName = ingredientName; }

    public Integer getIngredientQty() { return ingredientQty; }
    public void setIngredientQty(Integer ingredientQty) { this.ingredientQty = ingredientQty; }
}