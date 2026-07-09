package com.security.dto;

import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @Size(min = 5, max = 20) String username,
    String password,
    String role
){}
