package com.backend.gym.user.infrastructure.persistence;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import com.backend.gym.user.application.port.in.GetUserUseCase;
import com.backend.gym.user.application.port.in.GetUserUseCase.UserFilter;
import com.backend.gym.user.application.port.out.UserRepositoryPort;
import com.backend.gym.user.domain.User;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserJpaRepository jpaRepository;

    @Override
    public User save(User user) {
        return jpaRepository.save(UserEntity.fromDomain(user)).toDomain();
    }

    @Override
    public Optional<User> findById(UUID id) {
        return jpaRepository.findById(id).map(UserEntity::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(UserEntity::toDomain);
    }

    @Override
    public Page<User> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable)
            .map(UserEntity::toDomain);
    }

    @Override
    public Page<User> findAllByFilter(GetUserUseCase.UserFilter filter, Pageable pageable) {
        String query = filter.query();

        Page<UserEntity> entities = (query == null || query.isBlank())
            ? jpaRepository.findAll(pageable)
            : jpaRepository.findByNameContainingIgnoreCaseOrUsernameContainingIgnoreCase(query, query, pageable);

        return entities.map(UserEntity::toDomain);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpaRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public int downgradeExpiredPlans(LocalDateTime now) {
        return jpaRepository.downgradeExpiredPlans(now);
    }
}
