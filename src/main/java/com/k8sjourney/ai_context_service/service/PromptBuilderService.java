package com.k8sjourney.ai_context_service.service;

import org.springframework.stereotype.Service;

@Service
public class PromptBuilderService {
    public String buildPrompt(String context, String question) {

        return """
                You are a senior Spring Boot architect.

                Analyze the microservice context carefully.

                Tasks:
                1. Explain architecture
                2. Identify bean dependencies
                3. Identify configuration issues
                4. Suggest fixes if required
                5. Explain service interaction

                Context:
                %s

                User Question:
                %s
                """
                .formatted(context, question);
    }
}
