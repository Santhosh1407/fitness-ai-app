package com.ai.fitness_ai.orchestrator;

import com.ai.fitness_ai.dto.FitnessRequest;
import com.ai.fitness_ai.dto.FitnessResponse;
import com.ai.fitness_ai.dto.WorkoutPlan;
import com.ai.fitness_ai.service.FitnessAIService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class FitnessAIOrchestrator {

    private final FitnessAIService aiService;

    private final ObjectMapper objectMapper;

    public FitnessAIOrchestrator(FitnessAIService aiService, ObjectMapper objectMapper) {
        this.aiService = aiService;
        this.objectMapper = objectMapper;
    }

    public FitnessResponse createPlan(FitnessRequest request) {

        try {
            String result = aiService.generatePlan(request);

            WorkoutPlan plan =
                    objectMapper.readValue(result, WorkoutPlan.class);

            return new FitnessResponse(plan, false);
        } catch (Exception e) {
            throw new RuntimeException("AI response parsing failed", e);
        }

    }
}
