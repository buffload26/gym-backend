package com.backend.gym.competition.application.port.in;

import java.util.UUID;

import com.backend.gym.competition.domain.Competition;

public interface CancelCompetitionUseCase {
    Competition cancel(UUID id);
}