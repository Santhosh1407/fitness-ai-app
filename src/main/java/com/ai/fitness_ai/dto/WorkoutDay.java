package com.ai.fitness_ai.dto;

import java.util.List;

public record WorkoutDay(
        String day,
        List<String> exercises
) {}