package com.basketballmanager.attendance.dto;

import com.basketballmanager.attendance.domain.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * Attendance mark payload.
 */
public record AttendanceRequest(
        @NotNull Long studentId,
        @NotNull Long classId,
        @NotNull LocalDate attendanceDate,
        @NotNull AttendanceStatus status
) {
}
