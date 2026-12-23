package com.backend.gym.user.infrastructure.persistence;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserJpaRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findByEmail(String email);
    Page<UserEntity> findByNameContainingIgnoreCaseOrUsernameContainingIgnoreCase(
        String name, String username, Pageable pageable);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    @Modifying(clearAutomatically = true)
    @Query("""
        UPDATE UserEntity u
        SET u.plan = 'FREE', u.planExpiresAt = NULL, u.updatedAt = CURRENT_TIMESTAMP
        WHERE u.plan <> 'FREE'
        AND u.planExpiresAt IS NOT NULL
        AND u.planExpiresAt < :now
    """)
    int downgradeExpiredPlans(@Param("now") LocalDateTime now);
}