package com.ironlady.aiassistant.controller;

import com.ironlady.aiassistant.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private AIService aiService;

    @PostMapping
    public String chat(@RequestBody String message) {
        return aiService.generateResponse(message);
    }
}