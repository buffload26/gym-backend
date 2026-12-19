package com.backend.gym.user.domain;

public enum UserPlan {
    FREE(2),
    PRO(5),
    PREMIUM(Integer.MAX_VALUE);

    private final int maxActiveCompetitions;

    UserPlan(int maxActiveCompetitions) {
        this.maxActiveCompetitions = maxActiveCompetitions;
    }

    public int maxActiveCompetitions() {
        return maxActiveCompetitions;
    }
}