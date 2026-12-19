package com.backend.gym.user.infrastructure.scheduler;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.backend.gym.user.application.port.out.UserRepositoryPort;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserPlanExpirationScheduler {

    private static final Logger log = LoggerFactory.getLogger(UserPlanExpirationScheduler.class);

    private final UserRepositoryPort userRepository;

    @Scheduled(cron = "0 0 0 * * *")
    @Transactional
    public void downgradeExpiredPlans() {
        int affected = userRepository.downgradeExpiredPlans(LocalDateTime.now());

        if (affected > 0) {
            log.info("Downgraded {} users to FREE plan", affected);
        }
    }
}