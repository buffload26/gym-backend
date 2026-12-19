package com.backend.gym.shared.exception.competition;

import com.backend.gym.shared.exception.domain.BusinessException;

public class CompetitionParticipationLimitExceededException extends BusinessException {
    public CompetitionParticipationLimitExceededException(int limit) {
        super("Your current plan allows a maximum of " + limit + " active competitions");
    }
}