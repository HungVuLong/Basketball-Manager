package com.basketballmanager.training.dto;

import com.basketballmanager.employee.dto.EmployeeResponse;
import com.basketballmanager.training.domain.ClassLevel;

/**
 * Training class API response.
 */
public record TrainingClassResponse(
        Long id,
        String classCode,
        String className,
        EmployeeResponse coach,
        Integer maxStudents,
        ClassLevel level,
        long enrolledStudents
) {
}
