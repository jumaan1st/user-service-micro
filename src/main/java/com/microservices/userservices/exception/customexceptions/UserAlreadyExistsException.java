package com.microservices.userservices.exception.customexceptions;

import lombok.Getter;

@Getter
public class UserAlreadyExistsException extends RuntimeException {

    private final Object data;

    public UserAlreadyExistsException(String message) {
        super(message);
        this.data = null;
    }

    public UserAlreadyExistsException(String message, Object data) {
        super(message);
        this.data = data;
    }
}
