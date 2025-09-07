package com.json.project;

public class Feedback {
    private User user;
    private Recipe recipe;
    private int rating;

    public Feedback() {}
    public Feedback(User user, Recipe recipe, int rating) {
        this.user = user;
        this.recipe = recipe;
        this.rating = rating;
    }
    // Getters & Setters
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Recipe getRecipe() { return recipe; }
    public void setRecipe(Recipe recipe) { this.recipe = recipe; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

}
