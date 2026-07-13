package com.example.ats.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record JobRequestDTO(
    @NotBlank(message = "job cannot be blank")
    String title,
    @NotBlank(message = "job desc cannot be blank")
    String description,
    @NotNull(message = "req id cannot be blank")
    Long recruiterId) {}
