package com.ai.fitness_ai.dto;

import java.util.List;

public record WorkoutPlan(
        List<WorkoutDay> days
) {}
