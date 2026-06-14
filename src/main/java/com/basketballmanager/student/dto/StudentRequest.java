package com.basketballmanager.student.dto;

import com.basketballmanager.student.domain.StudentStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Student create/update payload.
 */
public record StudentRequest(
        @NotBlank @Size(max = 40) String code,
        @NotBlank @Size(max = 160) String fullName,
        @NotNull LocalDate dateOfBirth,
        @NotBlank @Size(max = 30) String gender,
        @Size(max = 40) String phone,
        String address,
        @DecimalMin("0.01") BigDecimal height,
        @DecimalMin("0.01") BigDecimal weight,
        @NotNull LocalDate joinDate,
        @NotNull StudentStatus status
) {
}
