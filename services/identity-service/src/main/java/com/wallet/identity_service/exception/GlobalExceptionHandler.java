package com.wallet.identity_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Centralized exception handler for handling application-wide exceptions.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * Handles exceptions thrown when a user attempts to register with an
     * email address that already exists in the system.
     *
     * @param exception The exception containing the duplicate email information.
     *
     * @return {@link ProblemDetail} response with HTTP status
     * {@code 409 Conflict} and the corresponding error message.
     */
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ProblemDetail duplicateEmailException(EmailAlreadyExistsException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT
            , exception.getMessage());
    }
}
