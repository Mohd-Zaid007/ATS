package com.example.ats.dto;

public record RegisterRequest(
String name,String email,String password,
    String role // "RECRUITER" or "CANDIDATE"
) {}
