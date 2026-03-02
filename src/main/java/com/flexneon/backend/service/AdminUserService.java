package com.flexneon.backend.service;

import com.flexneon.backend.dto.admin.AdminUserResponse;
import com.flexneon.backend.dto.admin.AssignAdminRoleRequest;
import com.flexneon.backend.dto.admin.ChangeAdminPasswordRequest;
import com.flexneon.backend.entity.User;
import com.flexneon.backend.exception.BadRequestException;
import com.flexneon.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminUserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void changePassword(Long adminUserId, ChangeAdminPasswordRequest request) {
        User user = userRepository.findById(adminUserId)
            .orElseThrow(() -> new BadRequestException("User not found"));

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new BadRequestException("Password cannot be changed for this account");
        }

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new BadRequestException("Current password is incorrect");
        }

        // Password validation is now handled by DTO @Pattern annotation
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        log.info("Admin password changed for user ID: {}", user.getId());
    }

    @Transactional
    public AdminUserResponse assignRole(AssignAdminRoleRequest request) {
        // Get current authenticated user
        String currentUserEmail = SecurityContextHolder.getContext().getAuthentication().getName();

        // Prevent self-promotion
        if (currentUserEmail.equals(request.getEmail())) {
            log.warn("User {} attempted to modify their own role", currentUserEmail);
            throw new BadRequestException("Cannot modify your own role");
        }

        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new BadRequestException("User not found with email: " + request.getEmail()));

        String requestedRole = request.getRole();
        String finalRole = (requestedRole == null || requestedRole.isBlank())
            ? "ADMIN"
            : requestedRole.trim().toUpperCase(Locale.ROOT);

        if (!finalRole.equals("ADMIN") && !finalRole.equals("EDITOR")) {
            throw new BadRequestException("Only ADMIN or EDITOR role can be assigned");
        }

        String previousRole = user.getRole();
        user.setRole(finalRole);
        user = userRepository.save(user);

        // Audit log
        log.warn("ROLE_ASSIGNMENT: User {} changed role of {} from {} to {}",
            currentUserEmail, user.getEmail(), previousRole, finalRole);

        return toAdminUserResponse(user);
    }

    private AdminUserResponse toAdminUserResponse(User user) {
        return AdminUserResponse.builder()
            .id(user.getId())
            .email(user.getEmail())
            .name(user.getName())
            .role(user.getRole())
            .provider(user.getProvider())
            .build();
    }
}
