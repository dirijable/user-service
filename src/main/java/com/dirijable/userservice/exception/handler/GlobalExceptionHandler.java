package com.dirijable.userservice.exception.handler;

import com.dirijable.userservice.dto.exception.ErrorResponse;
import com.dirijable.userservice.exception.base.UserServiceApplicationException;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                            HttpHeaders headers,
                                                                            HttpStatusCode status,
                                                                            WebRequest request) {
        Map<String, String> errors = ex.getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        error -> error.getDefaultMessage() == null ? "Invalid value" : error.getDefaultMessage(),
                        (oldValue, newValue) -> oldValue + "; " + newValue
                ));
        return buildErrorResponse(status.value(), "Validation error", errors);
    }

    @ExceptionHandler(UserServiceApplicationException.class)
    public ResponseEntity<Object> handleLmsException(UserServiceApplicationException ex) {
        return buildErrorResponse(ex.getStatus(), ex.getMessage(), null);
    }

    private ResponseEntity<Object> buildErrorResponse(Integer status, String message, Map<String, String> errors) {
        ErrorResponse errorResponse = new ErrorResponse(status, message, Instant.now(), errors);
        return ResponseEntity.status(status)
                .body(errorResponse);
    }
}



