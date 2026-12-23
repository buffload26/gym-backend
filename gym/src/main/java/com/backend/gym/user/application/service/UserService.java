package com.backend.gym.user.application.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.backend.gym.shared.exception.user.EmailAlreadyInUseException;
import com.backend.gym.shared.exception.user.UserNotFoundException;
import com.backend.gym.shared.exception.user.UsernameAlreadyInUseException;
import com.backend.gym.user.application.port.in.CreateUserUseCase;
import com.backend.gym.user.application.port.in.DeleteUserUseCase;
import com.backend.gym.user.application.port.in.GetUserUseCase;
import com.backend.gym.user.application.port.in.UpdateUserPlanUseCase;
import com.backend.gym.user.application.port.in.UpdateUserUseCase;
import com.backend.gym.user.application.port.out.UserRepositoryPort;
import com.backend.gym.user.domain.User;
import com.backend.gym.user.domain.UserPlan;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements
        CreateUserUseCase,
        GetUserUseCase,
        UpdateUserUseCase,
        UpdateUserPlanUseCase,
        DeleteUserUseCase {

    private final UserRepositoryPort repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User execute(CreateUserCommand command) {
        if (repository.existsByEmail(command.email())) {
            throw new EmailAlreadyInUseException(command.email());
        }

        if (repository.existsByUsername(command.username())) {
            throw new UsernameAlreadyInUseException(command.username());
        }

        String hashed = passwordEncoder.encode(command.password());

        User user = new User(
            null,
            command.name(),
            command.username(),
            command.email(),
            hashed,
            null,
            null,
            false,
            UserPlan.FREE,
            null,
            LocalDateTime.now(),
            LocalDateTime.now()
        );
        return repository.save(user);
    }

    @Override
    public User findById(UUID id) {
        return repository.findById(id)
            .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Override
    public User findByEmail(String email) {
        return repository.findByEmail(email)
            .orElseThrow(() -> new UserNotFoundException(email));
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public Page<User> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public Page<User> findAllByFilter(UserFilter filter, Pageable pageable) {
        return repository.findAllByFilter(filter, pageable);
    }

    @Override
    public User execute(UpdateUserCommand command) {
        User existing = findById(command.id());
        User updated = new User(
            existing.id(),
            command.name(),
            existing.username(),
            command.email(),
            existing.passwordHash(),
            existing.verificationCode(),
            existing.verificationCodeExpiresAt(),
            existing.isVerified(),
            existing.plan(),
            existing.planExpiresAt(),
            existing.createdAt(),
            LocalDateTime.now()
        );
        return repository.save(updated);
    }

    @Override
    public User execute(UpdateUserPlanCommand command) {
        User existing = findById(command.userId());

        LocalDateTime newExpiresAt = command.plan() == UserPlan.FREE
            ? null
            : LocalDateTime.now().plusDays(30);

        User updated = new User(
            existing.id(),
            existing.name(),
            existing.username(),
            existing.email(),
            existing.passwordHash(),
            existing.verificationCode(),
            existing.verificationCodeExpiresAt(),
            existing.isVerified(),
            command.plan(),
            newExpiresAt,
            existing.createdAt(),
            LocalDateTime.now()
        );

        return repository.save(updated);
    }

    @Override
    public void execute(UUID id) {
        findById(id);
        repository.deleteById(id);
    }
}
