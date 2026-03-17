package com.ai.fitness_ai.dto;

public record FitnessRequest(
        int age,
        double weight,
        String goal,
        String experienceLevel
) {}