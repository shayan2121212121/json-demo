package com.json.project;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) {
        try {
            // Create test objects
            Map<String, Object> preferences = new HashMap<>();
            preferences.put("diet", "vegetarian");
            preferences.put("allergies", Arrays.asList("peanuts", "shellfish"));

            User user = new User("shayan123", "shayan@example.com", preferences);

            Recipe recipe = new Recipe(
                "RCP-1001",
                "Garlic Tomato Chicken",
                Arrays.asList("500g chicken breast", "200g tomato", "2 cloves garlic"),
                Arrays.asList("Marinate chicken", "Cook garlic in oil", "Add chicken and tomatoes", "Simmer 10 min")
            );

            Feedback feedback = new Feedback(user, recipe, 9);

            // Initialize Jackson
            ObjectMapper mapper = new ObjectMapper();

            // ===== Serialization =====
            String jsonString = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(feedback);
            System.out.println("Serialized JSON:\n" + jsonString);

            // ===== Deserialization =====
            Feedback deserializedFeedback = mapper.readValue(jsonString, Feedback.class);
            System.out.println("\nDeserialized Object:");
            System.out.println("User: " + deserializedFeedback.getUser().getUsername());
            System.out.println("Email: " + deserializedFeedback.getUser().getEmail());
            System.out.println("Recipe Title: " + deserializedFeedback.getRecipe().getTitle());
            System.out.println("Rating: " + deserializedFeedback.getRating());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}