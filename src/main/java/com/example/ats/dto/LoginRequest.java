package com.example.ats.dto;

public record LoginRequest(
    String email,
    String password
) {}