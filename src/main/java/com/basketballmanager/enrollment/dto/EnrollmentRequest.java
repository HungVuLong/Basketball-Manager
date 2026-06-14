package com.basketballmanager.enrollment.dto;

import jakarta.validation.constraints.NotNull;

/**
 * Enrollment payload.
 */
public record EnrollmentRequest(@NotNull Long studentId) {
}
