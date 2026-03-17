package com.ai.fitness_ai.service;

import com.ai.fitness_ai.dto.FitnessRequest;
import com.ai.fitness_ai.prompt.FitnessPromptService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.stereotype.Service;

@Service
public class FitnessAIService {

    private final ChatClient chatClient;

    private final FitnessPromptService promptService;

    public FitnessAIService(ChatClient.Builder builder,
                            FitnessPromptService promptService) {

        this.chatClient = builder.build();
        this.promptService = promptService;
    }
    public String generatePlan(FitnessRequest request) {

        String prompt = promptService.buildPrompt(request);

        return chatClient.prompt()
                .user(prompt)
                .options(ChatOptions.builder()
                        .maxTokens(200)
                        .build())
                .call()
                .content();
    }
}
