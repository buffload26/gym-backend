package com.backend.gym.user.application.port.in;

import java.util.UUID;

import com.backend.gym.user.domain.User;
import com.backend.gym.user.domain.UserPlan;

public interface UpdateUserPlanUseCase {
    User execute(UpdateUserPlanCommand command);

    record UpdateUserPlanCommand(
        UUID userId,
        UserPlan plan
    ) {}
}