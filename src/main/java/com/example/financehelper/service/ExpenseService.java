package com.example.financehelper.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ExpenseService {

    // private final ExpenseRepository expenseRepository;
    private final ChatClient chatClient;
    
    public ExpenseService(
                          ChatClient.Builder chatClientBuilder) {
        // this.expenseRepository = expenseRepository;
        this.chatClient = chatClientBuilder.build();
    }

    public String processMessage(String message) {

        return chatClient.prompt()
                 .user(message)
                 .call()
                 .content();

    }
}
