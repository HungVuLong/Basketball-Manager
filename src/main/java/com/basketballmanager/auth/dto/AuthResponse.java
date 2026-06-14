package com.basketballmanager.auth.dto;

/**
 * JWT login response.
 */
public record AuthResponse(String token, UserResponse user) {
}
