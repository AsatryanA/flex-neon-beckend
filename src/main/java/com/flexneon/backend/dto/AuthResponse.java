package com.flexneon.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String type;
    private UserInfoResponse user;

    public AuthResponse(String token, UserInfoResponse user) {
        this.token = token;
        this.type = "Bearer";
        this.user = user;
    }
}
