package com.basketballmanager.enrollment.dto;

import com.basketballmanager.student.dto.StudentResponse;
import java.time.Instant;

/**
 * Student enrollment API response.
 */
public record ClassStudentResponse(
        Long id,
        Long classId,
        StudentResponse student,
        Instant joinedAt
) {
}
