package com.wallet.identity_service.persistence;

import com.wallet.identity_service.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Contract for all the data related operations for User.
 */
public interface UserRepository extends JpaRepository<User, UUID> {

    /**
     * Checks whether a user with the specified email address exists in the
     * system.
     *
     * @param email The email address of the user.
     *
     * @return {@code true} If the email address is present.
     */
    boolean existsByEmail(String email);
}
