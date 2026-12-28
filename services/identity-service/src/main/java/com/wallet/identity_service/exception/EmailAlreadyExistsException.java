package com.wallet.identity_service.exception;

/**
 * Exception thrown when attempting to register a user with an email address
 * that already exists in the system.
 */
public class EmailAlreadyExistsException extends RuntimeException {
    /**
     * Constructs an {@code EmailAlreadyExistsException} with the specified
     * email address.
     *
     * @param email The email address that already exists in the system.
     */
    public EmailAlreadyExistsException(String email) {
        super("Email already exists: " + email);
    }
}