package com.backend.gym.user.application.port.out;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.backend.gym.user.application.port.in.GetUserUseCase.UserFilter;
import com.backend.gym.user.domain.User;

public interface UserRepositoryPort {
    User save(User user);
    Optional<User> findById(UUID id);
    Optional<User> findByEmail(String email);
    Page<User> findAll(Pageable pageable);
    Page<User> findAllByFilter(UserFilter filter, Pageable pageable);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    void deleteById(UUID id);
    int downgradeExpiredPlans(LocalDateTime now);
}
