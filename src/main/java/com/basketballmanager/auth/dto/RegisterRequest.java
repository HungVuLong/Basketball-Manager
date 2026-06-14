package com.basketballmanager.auth.dto;

import com.basketballmanager.shared.domain.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * User registration payload.
 */
public record RegisterRequest(
        @NotBlank @Size(max = 80) String username,
        @NotBlank @Size(min = 8, max = 72) String password,
        @NotBlank @Email @Size(max = 160) String email,
        @NotNull UserRole role
) {
}
