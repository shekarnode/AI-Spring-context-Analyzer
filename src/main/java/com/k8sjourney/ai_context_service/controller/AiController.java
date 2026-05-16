package com.k8sjourney.ai_context_service.controller;


import com.k8sjourney.ai_context_service.model.AiRequest;
import com.k8sjourney.ai_context_service.model.AiResponse;
import com.k8sjourney.ai_context_service.service.AiQueryService;
import com.k8sjourney.ai_context_service.service.ContextCollectorService;
import com.k8sjourney.ai_context_service.service.ContextProcessorService;
import com.k8sjourney.ai_context_service.service.PromptBuilderService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/ai")
public class AiController {
    private final ContextCollectorService collectorService;
    private final ContextProcessorService processorService;
    private final PromptBuilderService promptBuilderService;
    private final AiQueryService aiQueryService;

    public AiController(ContextCollectorService collectorService,
                        ContextProcessorService processorService,
                        PromptBuilderService promptBuilderService,
                        AiQueryService aiQueryService) {

        this.collectorService = collectorService;
        this.processorService = processorService;
        this.promptBuilderService = promptBuilderService;
        this.aiQueryService = aiQueryService;
    }

    @PostMapping("/ask")
    public AiResponse ask(@RequestBody AiRequest request) {

        Map<String, String> contextMap = collectorService.collectContext();

        String processedContext = processorService.process(contextMap);

        String prompt = promptBuilderService.buildPrompt(
                processedContext,
                request.getQuestion()
        );

        String aiResponse = aiQueryService.ask(prompt);

        return new AiResponse(aiResponse);
    }
}
