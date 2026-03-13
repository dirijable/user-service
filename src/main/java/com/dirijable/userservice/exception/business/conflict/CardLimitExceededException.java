package com.dirijable.userservice.exception.business.conflict;

import com.dirijable.userservice.exception.base.UserServiceApplicationException;
import org.springframework.http.HttpStatus;

public class CardLimitExceededException extends UserServiceApplicationException {

    public CardLimitExceededException(String message) {
        super(message, HttpStatus.CONFLICT.value());
    }
}
