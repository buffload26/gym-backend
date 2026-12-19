package com.backend.gym.user.infrastructure.persistence;

import com.backend.gym.user.domain.User;
import com.backend.gym.user.domain.UserPlan;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(name = "username", unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 180)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "verification_code", length = 6)
    private String verificationCode;

    @Column(name = "verification_code_expires_at")
    private LocalDateTime verificationCodeExpiresAt;

    @Column(name = "is_verified", nullable = false)
    private boolean isVerified;

    @Enumerated(EnumType.STRING)
    @Column(name = "plan", nullable = false, length = 20)
    @Builder.Default
    private UserPlan plan = UserPlan.FREE;

    @Column(name = "plan_expires_at")
    private LocalDateTime planExpiresAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public User toDomain() {
        return new User(
            id, name, username, email, passwordHash,
            verificationCode, verificationCodeExpiresAt, isVerified,
            plan, planExpiresAt,
            createdAt, updatedAt
        );
    }

    public static UserEntity fromDomain(User user) {
        return UserEntity.builder()
            .id(user.id())
            .name(user.name())
            .username(user.username())
            .email(user.email())
            .passwordHash(user.passwordHash())
            .verificationCode(user.verificationCode())
            .verificationCodeExpiresAt(user.verificationCodeExpiresAt())
            .isVerified(user.isVerified())
            .plan(user.plan())
            .planExpiresAt(user.planExpiresAt())
            .createdAt(user.createdAt())
            .updatedAt(user.updatedAt())
            .build();
    }
}