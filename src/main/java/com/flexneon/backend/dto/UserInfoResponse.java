package com.flexneon.backend.dto;

import com.flexneon.backend.entity.AuthProvider;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class UserInfoResponse {
    private Long id;
    private String email;
    private String name;
    private AuthProvider provider;
    private String role;
    private String language;
}
