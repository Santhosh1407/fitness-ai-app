package com.ai.fitness_ai.prompt;

import com.ai.fitness_ai.dto.FitnessRequest;
import org.springframework.stereotype.Service;

@Service
public class FitnessPromptService {
    public String buildPrompt(FitnessRequest request) {

        return """
                You are a certified fitness trainer.
                Create a simple weekly workout plan.
                
                Return STRICT JSON.
                Generate ONLY 5 days plan.
                Each day MAX 4 exercises.
                Use short names.
                                
                Example format:
                {
                  "days": [
                    {
                      "day": "Monday",
                      "exercises": ["Squat", "Bench Press"]
                    }
                  ]
                }
                                
                Now generate plan.

                Age: %d
                Weight: %.1f kg
                Goal: %s
                Experience: %s

                """
                .formatted(request.age(),
                        request.weight(),
                        request.goal(),
                        request.experienceLevel());
    }
}
