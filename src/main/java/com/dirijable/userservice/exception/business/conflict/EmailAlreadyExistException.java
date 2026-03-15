package com.dirijable.userservice.exception.business.conflict;

import com.dirijable.userservice.exception.base.UserServiceApplicationException;
import org.springframework.http.HttpStatus;

public class EmailAlreadyExistException extends UserServiceApplicationException {

    public EmailAlreadyExistException(String message) {
        super(message, HttpStatus.CONTINUE.value());
    }
}
