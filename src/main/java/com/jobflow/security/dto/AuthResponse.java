package com.jobflow.security.dto;

public record AuthResponse(
        String token,
        String type
) {}