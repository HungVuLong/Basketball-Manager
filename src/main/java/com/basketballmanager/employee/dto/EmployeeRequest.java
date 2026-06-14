package com.basketballmanager.employee.dto;

import com.basketballmanager.shared.domain.UserRole;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Employee create/update payload.
 */
public record EmployeeRequest(
        @NotBlank @Size(max = 40) String employeeCode,
        @NotBlank @Size(max = 160) String fullName,
        @NotNull UserRole role,
        @Size(max = 40) String phone,
        @NotBlank @Email @Size(max = 160) String email,
        @NotNull LocalDate hireDate,
        @NotNull @DecimalMin("0.00") BigDecimal salary
) {
}
