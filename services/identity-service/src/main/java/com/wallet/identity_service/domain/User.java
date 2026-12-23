package com.wallet.identity_service.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

import java.time.Instant;
import java.util.UUID;

/**
 * A User in the system.
 */
@Entity
@Table(name = "users")
public class User {
    @Id
    private UUID id;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Email
    @Column(nullable = false, unique = true)
    private String email;

    @Column
    private String fullName;

    @Column(nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column
    private Role role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserStatus status;

    // Needed by JPA.
    protected User() {
    }
    ;

    /**
     * Registers a new user in the system.
     *
     * @param email The email address of a user.
     * @param name The name of the user.
     * @param password The secret credential of a user.
     *
     * @return A new user in the system.
     */
    public static User register(final String email
        , final String name
        , final String password) {
        final var user = new User();

        user.id = UUID.randomUUID();
        user.createdAt = Instant.now();
        user.email = email;
        user.fullName = name;
        user.passwordHash = password;
        user.role = Role.CUSTOMER;
        user.status = UserStatus.ACTIVE;

        return user;
    }

    /**
     * Gets the UUID of a user.
     *
     * @return The UUID of a user.
     */
    public UUID getId() {
        return id;
    }

    /**
     * Gets the creation timestamp of a user.
     *
     * @return The creation timestamp of a user.
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    /**
     * Gets the email address of a user.
     *
     * @return The email address of a user.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets the name of a user.
     *
     * @return The name of a user.
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Gets the password of a user.
     *
     * @return The password of a user.
     */
    public String getPasswordHash() {
        return passwordHash;
    }

    /**
     * Gets the role of a user in the system.
     *
     * @return The role of a user in the system.
     */
    public Role getRole() {
        return role;
    }

    /**
     * Gets the status of a user.
     *
     * @return The status of a user.
     */
    public UserStatus getStatus() {
        return status;
    }
}