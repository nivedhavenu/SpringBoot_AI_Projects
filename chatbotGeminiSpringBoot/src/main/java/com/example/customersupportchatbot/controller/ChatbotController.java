package com.example.customersupportchatbot.controller;

import com.example.customersupportchatbot.model.ChatRequest;
import com.example.customersupportchatbot.model.ChatResponse;
import com.example.customersupportchatbot.model.EnhancedChatResponse;
import com.example.customersupportchatbot.service.GeminiAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;      
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.Map;

@RestController
@RequestMapping("/api/chatbot")
public class ChatbotController {
    private final GeminiAIService geminiAIService;

    @Autowired
    public ChatbotController(GeminiAIService geminiAIService) {
        this.geminiAIService = geminiAIService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        //Validate the incoming request
    
        if (request.getQuery() == null || request.getQuery().trim().isEmpty()) {
            return new ChatResponse("Please provide a valid question or message.");
        }
        // Get a response from the Gemini AI service
        String aiResponse = geminiAIService.generateResponse(request.getQuery());
        // Return the response
        return new ChatResponse(aiResponse); 

    }

    @PostMapping("/enhancedChat")
    public EnhancedChatResponse enhancedChat(@RequestBody ChatRequest request) {
        // Validate the incoming request
        if (request.getQuery() == null || request.getQuery().trim().isEmpty()) {
            return new EnhancedChatResponse("Please provide a valid question or message.", "error");
        }
        // Get a response from the Gemini AI service
        Map<String, String> aiResponse = geminiAIService.generateResponseWithCategory(request.getQuery());
        // Return the response
        return new EnhancedChatResponse(aiResponse.get("response"), aiResponse.get("category"));
    }
}