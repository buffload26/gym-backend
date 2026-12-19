package com.backend.gym.user.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public record User(
    UUID id,
    String name,
    String username,
    String email,
    String passwordHash,
    String verificationCode,
    LocalDateTime verificationCodeExpiresAt,
    boolean isVerified,
    UserPlan plan,
    LocalDateTime planExpiresAt,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public UserPlan getEffectivePlan() {
        if (plan != UserPlan.FREE && planExpiresAt != null && planExpiresAt.isBefore(LocalDateTime.now())) {
            return UserPlan.FREE;
        }
        return plan;
    }
}