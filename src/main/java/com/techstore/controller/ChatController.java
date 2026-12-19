package com.techstore.controller;

import org.springframework.web.bind.annotation.*;

import com.techstore.service.ChatService;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = {
	    "http://localhost:5173",
	    "https://techstore-vercel-green.vercel.app"
	})
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public String chat(@RequestBody ChatRequest request) {
        return chatService.chat(request.message());
    }

    public record ChatRequest(String message) {
    }
}

//1. @RestController – Creates a REST API controller.
//2. @RequestMapping("/api/chat") – Defines the API URL.
//3. @PostMapping – Accepts POST requests.
//4. @RequestBody – Receives the user's message.
//5. chatService.chat() – Sends the message to Groq through Spring AI.

