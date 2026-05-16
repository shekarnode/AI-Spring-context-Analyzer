package com.k8sjourney.ai_context_service.service;


import com.k8sjourney.ai_context_service.client.ActuatorClient;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ContextCollectorService {

    private final ActuatorClient actuatorClient;

    public ContextCollectorService(ActuatorClient actuatorClient) {
        this.actuatorClient = actuatorClient;
    }

    public Map<String, String> collectContext() {

        Map<String, String> contextMap = new HashMap<>();

        String orderBeans = actuatorClient.getBeans("order-service", 8083);
        String orderEnv = actuatorClient.getEnv("order-service", 8083);

        String paymentBeans = actuatorClient.getBeans("payment-service", 8082);
        String paymentEnv = actuatorClient.getEnv("payment-service", 8082);

        contextMap.put("orderBeans", orderBeans);
        contextMap.put("orderEnv", orderEnv);

        contextMap.put("paymentBeans", paymentBeans);
        contextMap.put("paymentEnv", paymentEnv);

        return contextMap;
    }
}
