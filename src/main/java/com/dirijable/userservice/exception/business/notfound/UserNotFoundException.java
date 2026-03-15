package com.dirijable.userservice.exception.business.notfound;

import com.dirijable.userservice.exception.base.UserServiceApplicationException;
import org.springframework.http.HttpStatus;

public class UserNotFoundException extends UserServiceApplicationException {

    public UserNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND.value());
    }
}
