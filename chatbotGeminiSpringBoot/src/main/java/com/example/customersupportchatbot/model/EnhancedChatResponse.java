package com.example.customersupportchatbot.model;

public class EnhancedChatResponse {

    private String response;
    private String category;

    // Default constructor
    public EnhancedChatResponse() {
    }

    // Parameterized constructor
    public EnhancedChatResponse(String response, String category) {
        this.response = response;
        this.category = category;
    } 
    
    // Getters and Setters
    public String getResponse() {
        return response;
    }

    public String getCategory() {
        return category;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
