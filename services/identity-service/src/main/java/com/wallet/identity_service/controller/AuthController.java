package com.wallet.identity_service.controller;

import com.wallet.identity_service.dto.RegisterUserRequest;
import com.wallet.identity_service.dto.UserResponse;
import com.wallet.identity_service.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/list")
    public ResponseEntity<List<UserResponse>> getAllUsers(final Pageable pageable){
        final var response = authService.getUsers(pageable);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<UserResponse> registerNewUser
        (@Valid @RequestBody final RegisterUserRequest request){
        final var response = authService.registerUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}