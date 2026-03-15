package com.dirijable.userservice.exception.business.notfound;

import com.dirijable.userservice.exception.base.UserServiceApplicationException;
import org.springframework.http.HttpStatus;

public class CardNotFoundException extends UserServiceApplicationException {

    public CardNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND.value());
    }
}
