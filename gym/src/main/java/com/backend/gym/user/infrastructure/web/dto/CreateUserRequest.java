package com.backend.gym.user.infrastructure.web.dto;

public record CreateUserRequest(
    String name,
    String username,
    String email,
    String password
) {}
