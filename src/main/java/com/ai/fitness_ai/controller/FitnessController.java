package com.ai.fitness_ai.controller;

import com.ai.fitness_ai.dto.FitnessRequest;
import com.ai.fitness_ai.dto.FitnessResponse;
import com.ai.fitness_ai.orchestrator.FitnessAIOrchestrator;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fitness")
public class FitnessController {

    private final FitnessAIOrchestrator orchestrator;

    public FitnessController(FitnessAIOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @PostMapping("/plan")
    public FitnessResponse generate(@RequestBody FitnessRequest request) {
        return orchestrator.createPlan(request);
    }
}
