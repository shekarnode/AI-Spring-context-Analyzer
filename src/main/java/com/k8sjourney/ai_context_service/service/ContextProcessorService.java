package com.k8sjourney.ai_context_service.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ContextProcessorService {
    public String process(Map<String, String> contextMap) {

        return """
                ORDER SERVICE BEANS:
                %s

                ORDER SERVICE ENV:
                %s

                PAYMENT SERVICE BEANS:
                %s

                PAYMENT SERVICE ENV:
                %s
                """
                .formatted(
                        contextMap.get("orderBeans"),
                        contextMap.get("orderEnv"),
                        contextMap.get("paymentBeans"),
                        contextMap.get("paymentEnv")
                );
    }
}
