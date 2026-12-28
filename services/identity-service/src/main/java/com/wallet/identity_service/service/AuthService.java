package com.wallet.identity_service.service;

import com.wallet.identity_service.domain.User;
import com.wallet.identity_service.dto.RegisterUserRequest;
import com.wallet.identity_service.dto.UserResponse;
import com.wallet.identity_service.exception.EmailAlreadyExistsException;
import com.wallet.identity_service.persistence.UserRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Describes all the operations related to authorization.
 */
@Service
public class AuthService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public AuthService (UserRepository userRepository
        , PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Gets all the users present in the system.
     *
     * @param pageable Paging and sorting information.
     *
     * @return All the users present in the system.
     */
    @Transactional(readOnly = true)
    public List<UserResponse> getUsers(final Pageable pageable) {
        return userRepository.findAll(pageable)
                             .stream()
                             .map(UserResponse::getUserResponse)
                             .toList();
    }

    /**
     * Registers a new user in the system.
     *
     * @param request The request containing the details of a user.
     *
     * @return The response containing whether the user has been successfully
     * registered or not.
     */
    public UserResponse registerUser(final RegisterUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(request.email());
        }

        final var user = User.register(request.email()
            , request.name()
            , passwordEncoder.encode(request.password()));

        userRepository.saveAndFlush(user);

        return UserResponse.getUserResponse(user);
    }
}