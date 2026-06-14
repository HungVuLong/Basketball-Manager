package com.basketballmanager.auth.dto;

import com.basketballmanager.shared.domain.UserRole;
import java.time.Instant;

/**
 * Public user profile response.
 */
public record UserResponse(
        Long id,
        String username,
        String email,
        UserRole role,
        Instant createdAt
) {
}
