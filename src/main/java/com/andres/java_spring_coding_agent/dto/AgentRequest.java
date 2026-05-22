package com.andres.java_spring_coding_agent.dto;

import jakarta.validation.constraints.NotBlank;

public record AgentRequest(
        @NotBlank(message = "Prompt is required")
        String prompt
) {
}
