package com.basketballmanager.shared.exception;

import java.time.Instant;
import java.util.Map;

/**
 * Standard API error response.
 */
public record ApiError(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> validationErrors
) {
}
