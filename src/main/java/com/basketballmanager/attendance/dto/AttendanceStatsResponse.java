package com.basketballmanager.attendance.dto;

/**
 * Attendance aggregate metrics for a student or class.
 */
public record AttendanceStatsResponse(
        long present,
        long absent,
        long late,
        long total
) {
}
