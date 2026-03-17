package com.ai.fitness_ai.dto;
public record FitnessResponse(
        WorkoutPlan workoutPlan,
        boolean fromCache
) {}
