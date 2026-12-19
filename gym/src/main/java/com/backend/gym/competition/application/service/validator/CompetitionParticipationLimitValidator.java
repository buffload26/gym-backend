package com.backend.gym.competition.application.service.validator;

import org.springframework.stereotype.Component;

import com.backend.gym.competition.application.port.out.CompetitionParticipantRepositoryPort;
import com.backend.gym.competition.domain.CompetitionParticipantStatus;
import com.backend.gym.shared.exception.competition.CompetitionParticipationLimitExceededException;
import com.backend.gym.user.domain.User;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CompetitionParticipationLimitValidator {

    private final CompetitionParticipantRepositoryPort participantRepository;

    public void validate(User user) {
        int limit = user.plan().maxActiveCompetitions();

        long activeCount = participantRepository.countByUserIdAndStatus(
            user.id(),
            CompetitionParticipantStatus.ACCEPTED
        );

        if (activeCount >= limit) {
            throw new CompetitionParticipationLimitExceededException(limit);
        }
    }
}