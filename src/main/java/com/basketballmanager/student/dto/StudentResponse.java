package com.basketballmanager.student.dto;

import com.basketballmanager.student.domain.StudentStatus;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Student API response.
 */
public record StudentResponse(
        Long id,
        String code,
        String fullName,
        LocalDate dateOfBirth,
        String gender,
        String phone,
        String address,
        BigDecimal height,
        BigDecimal weight,
        LocalDate joinDate,
        StudentStatus status
) {
}
