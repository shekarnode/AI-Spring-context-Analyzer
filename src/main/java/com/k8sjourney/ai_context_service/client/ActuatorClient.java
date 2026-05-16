package com.k8sjourney.ai_context_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ActuatorClient {
    private final WebClient webClient;

    public ActuatorClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public String getBeans(String serviceName, int port) {

        return webClient.get()
                .uri("http://" + serviceName + ":" + port + "/actuator/beans")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public String getEnv(String serviceName, int port) {

        return webClient.get()
                .uri("http://" + serviceName + ":" + port + "/actuator/env")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public String getConditions(String serviceName, int port) {

        return webClient.get()
                .uri("http://" + serviceName + ":" + port + "/actuator/conditions")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
