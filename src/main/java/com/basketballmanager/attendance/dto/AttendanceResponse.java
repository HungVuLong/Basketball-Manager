package com.basketballmanager.attendance.dto;

import com.basketballmanager.attendance.domain.AttendanceStatus;
import java.time.LocalDate;

/**
 * Attendance API response.
 */
public record AttendanceResponse(
        Long id,
        Long studentId,
        String studentName,
        Long classId,
        String className,
        LocalDate attendanceDate,
        AttendanceStatus status
) {
}
