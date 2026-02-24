package com.software1.dto.response;

public record LoginResponse(
        String token,
        String email,
        String role
) {}