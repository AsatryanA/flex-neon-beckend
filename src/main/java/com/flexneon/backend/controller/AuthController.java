package com.flexneon.backend.controller;

import com.flexneon.backend.dto.*;
import com.flexneon.backend.security.CustomUserDetails;
import com.flexneon.backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        log.info("User registration attempt");
        AuthResponse response = authService.register(request);
        log.info("User registered successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        log.info("User login attempt");
        AuthResponse response = authService.login(request);
        log.info("User logged in successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/google")
    public ResponseEntity<AuthResponse> googleAuth(@Valid @RequestBody GoogleAuthRequest request) {
        log.info("Google OAuth authentication attempt");
        AuthResponse response = authService.googleAuth(request);
        log.info("Google OAuth authentication successful");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<UserInfoResponse> getCurrentUser(@AuthenticationPrincipal CustomUserDetails userDetails) {
        log.debug("Fetching current user info for user ID: {}", userDetails.getId());
        UserInfoResponse userInfo = authService.getCurrentUser(userDetails.getId());
        return ResponseEntity.ok(userInfo);
    }

    @PatchMapping("/language")
    public ResponseEntity<UserInfoResponse> updateLanguage(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody UpdateLanguageRequest request
    ) {
        log.info("Updating language preference for user ID: {}", userDetails.getId());
        UserInfoResponse userInfo = authService.updateLanguage(userDetails.getId(), request.getLanguage());
        return ResponseEntity.ok(userInfo);
    }
}
