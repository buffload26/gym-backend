package com.backend.gym.shared.exception.user;

import com.backend.gym.shared.exception.domain.AlreadyExistsException;

public class UsernameAlreadyInUseException extends AlreadyExistsException {
    public UsernameAlreadyInUseException(String username) {
        super("Username already in use: " + username);
    }
}