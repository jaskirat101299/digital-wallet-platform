package com.wallet.identity_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request for creating a new user in the system.
 *
 * @param email The email address of the user.
 * @param password The user secret.
 * @param name The name of the user.
 */
public record RegisterUserRequest(
    @NotBlank @Email String email,
    @NotBlank @Size(min = 8, max = 64) String password,
    @NotBlank @Size(max = 100) String name
) {
}