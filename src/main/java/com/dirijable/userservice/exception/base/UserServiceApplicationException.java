package com.dirijable.userservice.exception.base;

import lombok.Getter;

@Getter
public class UserServiceApplicationException extends RuntimeException {
    private int status;

    protected UserServiceApplicationException(String message, int status) {
        super(message);
        this.status = status;
    }
}
