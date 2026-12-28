package com.wallet.identity_service.dto;

import com.wallet.identity_service.domain.Role;
import com.wallet.identity_service.domain.User;

import java.time.Instant;
import java.util.UUID;

/**
 * Response for fetching a user already present in the system.
 *
 * @param id The UUID of the user.
 * @param email The email address of the user.
 * @param name The name of the user.
 * @param role The role of the user in the system.
 * @param createdAt The timestamp at which the user was created.
 */
public record UserResponse(
    UUID id,
    String email,
    String name,
    Role role,
    Instant createdAt
) {

    /**
     * Gets the user response from the user entity.
     *
     * @param user The newly created user in the system.
     *
     * @return The user response.
     */
    public static UserResponse getUserResponse(final User user) {
        return new UserResponse(user.getId()
            , user.getEmail()
            , user.getFullName()
            , user.getRole()
            , user.getCreatedAt());
    }
}