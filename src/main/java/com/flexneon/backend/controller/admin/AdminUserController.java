package com.flexneon.backend.controller.admin;

import com.flexneon.backend.dto.admin.AdminUserResponse;
import com.flexneon.backend.dto.admin.AssignAdminRoleRequest;
import com.flexneon.backend.dto.admin.ChangeAdminPasswordRequest;
import com.flexneon.backend.security.CustomUserDetails;
import com.flexneon.backend.service.AdminUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final AdminUserService adminUserService;

    @PostMapping("/change-password")
    public ResponseEntity<Void> changePassword(
        @AuthenticationPrincipal CustomUserDetails userDetails,
        @Valid @RequestBody ChangeAdminPasswordRequest request
    ) {
        adminUserService.changePassword(userDetails.getId(), request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping({"/assign-role", "/promote"})
    public ResponseEntity<AdminUserResponse> assignRole(
        @Valid @RequestBody AssignAdminRoleRequest request
    ) {
        return ResponseEntity.ok(adminUserService.assignRole(request));
    }
}
