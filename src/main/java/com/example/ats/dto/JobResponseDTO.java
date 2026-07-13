package com.example.ats.dto;

public record JobResponseDTO(
    Long id,
    String title,
    String description,
    String recruiterName
) {}