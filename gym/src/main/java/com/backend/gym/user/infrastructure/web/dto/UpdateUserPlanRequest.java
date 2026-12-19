package com.backend.gym.user.infrastructure.web.dto;

import com.backend.gym.user.domain.UserPlan;

public record UpdateUserPlanRequest(
    UserPlan plan
) {}