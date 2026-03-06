package com.flexneon.backend.service;

import com.flexneon.backend.dto.*;
import com.flexneon.backend.entity.AuthProvider;
import com.flexneon.backend.entity.User;
import com.flexneon.backend.exception.BadRequestException;
import com.flexneon.backend.exception.EmailAlreadyExistsException;
import com.flexneon.backend.repository.UserRepository;
import com.flexneon.backend.security.JwtTokenProvider;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final AuthenticationManager authenticationManager;
    private final GoogleTokenVerifier googleTokenVerifier;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Registration failed - email already exists");
            throw new EmailAlreadyExistsException("Email is already registered");
        }

        log.info("Creating new user account");
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .provider(AuthProvider.LOCAL)
                .build();

        user = userRepository.save(user);
        log.info("User account created successfully with ID: {}", user.getId());

        String token = tokenProvider.generateToken(user.getId(), user.getEmail());
        log.debug("JWT token generated for user ID: {}", user.getId());

        return new AuthResponse(token, toUserInfo(user));
    }

    public AuthResponse login(LoginRequest request) {
        log.debug("Authenticating user");
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        log.debug("Authentication successful");

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> {
                    log.error("User not found after authentication");
                    return new BadRequestException("User not found");
                });

        String token = tokenProvider.generateToken(user.getId(), user.getEmail());
        log.info("Login successful for user ID: {}", user.getId());

        return new AuthResponse(token, toUserInfo(user));
    }

    public AuthResponse googleAuth(GoogleAuthRequest request) {
        log.debug("Verifying Google ID token");
        GoogleIdToken.Payload payload = googleTokenVerifier.verify(request.getCredential());
        if (payload == null) {
            log.error("Invalid Google token received");
            throw new BadRequestException("Invalid Google token");
        }

        String email = payload.getEmail();
        String name = (String) payload.get("name");
        String googleId = payload.getSubject();
        log.debug("Google authentication attempt");

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null) {
            log.info("Creating new user from Google authentication");
            user = User.builder()
                    .email(email)
                    .name(name != null ? name : email)
                    .provider(AuthProvider.GOOGLE)
                    .providerId(googleId)
                    .build();
            user = userRepository.save(user);
            log.info("New Google user created with ID: {}", user.getId());
        } else {
            log.info("Existing user logged in via Google with ID: {}", user.getId());
        }

        String token = tokenProvider.generateToken(user.getId(), user.getEmail());
        return new AuthResponse(token, toUserInfo(user));
    }

    public UserInfoResponse getCurrentUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BadRequestException("User not found"));
        return toUserInfo(user);
    }

    public UserInfoResponse updateLanguage(Long userId, String language) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BadRequestException("User not found"));

        user.setLanguage(language.toLowerCase(Locale.ROOT));
        user = userRepository.save(user);
        return toUserInfo(user);
    }

    private UserInfoResponse toUserInfo(User user) {
        return UserInfoResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .provider(user.getProvider())
                .role(user.getRole())
                .language(user.getLanguage())
                .build();
    }
}
