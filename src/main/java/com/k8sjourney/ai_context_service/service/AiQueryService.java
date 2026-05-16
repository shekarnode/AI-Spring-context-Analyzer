package com.k8sjourney.ai_context_service.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiQueryService {

    private final ChatClient chatClient;

    public AiQueryService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String ask(String prompt) {

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
