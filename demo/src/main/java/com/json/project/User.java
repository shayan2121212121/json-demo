package com.json.project;

import java.util.*;

public class User {
    private String username;
    private String email;
    private Map<String, Object> preferences;

    public User() {} // Needed for deserialization
    public User(String username, String email, Map<String, Object> preferences) {
        this.username = username;
        this.email = email;
        this.preferences = preferences;
    }
    // Getters & Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Map<String, Object> getPreferences() { return preferences; }
    public void setPreferences(Map<String, Object> preferences) { this.preferences = preferences; }
}