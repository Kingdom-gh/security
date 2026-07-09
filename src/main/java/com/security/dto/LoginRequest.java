package com.security.dto;

import jakarta.validation.constraints.Size;

public record LoginRequest(
    @Size(min = 3, max = 20) String username,
    String password
) {
}
