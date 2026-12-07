package com.jobflow.security.dto;

public record LoginRequest(
        String email,
        String password
) {}