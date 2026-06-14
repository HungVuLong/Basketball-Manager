package com.basketballmanager.employee.dto;

import com.basketballmanager.shared.domain.UserRole;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Employee API response.
 */
public record EmployeeResponse(
        Long id,
        String employeeCode,
        String fullName,
        UserRole role,
        String phone,
        String email,
        LocalDate hireDate,
        BigDecimal salary
) {
}
