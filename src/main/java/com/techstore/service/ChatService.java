package com.techstore.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.techstore.toll.ProductTools;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(
            ChatClient.Builder builder,
            ProductTools productTools) {

        this.chatClient = builder
                .defaultTools(productTools)
                .build();
    }

    public String chat(String message) {

        return chatClient.prompt()
                .system("""
                    You are TechStore's AI Shopping Assistant.

                    Help customers find products from the TechStore catalog.
                    Use the available product search tool whenever customers
                    ask about products.

                    Recommend only products returned by the tool.
                    Never invent product names or prices.

                    Product prices are in Indian Rupees (INR).
                    Be friendly and concise.
                    """)
                .user(message)
                .call()
                .content();
    }
}

//- ProductTools productTools: Injects our product tools into ChatService.
//- .defaultTools(productTools): Makes the search tool available to Groq.
//- .system(...): Defines the chatbot's role and rules.

//- @Service – Marks this class as a Spring service.
//- ChatClient – Spring AI component used to communicate with the LLM.
//- ChatClient.Builder – Creates the ChatClient.
//- chat() – Accepts the user's question.
//- .call().content() – Sends the question to Groq and gets the response.
