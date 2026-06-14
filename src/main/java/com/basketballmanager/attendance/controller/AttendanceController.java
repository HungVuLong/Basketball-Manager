package com.basketballmanager.attendance.controller;

import com.basketballmanager.attendance.dto.AttendanceRequest;
import com.basketballmanager.attendance.dto.AttendanceResponse;
import com.basketballmanager.attendance.dto.AttendanceStatsResponse;
import com.basketballmanager.attendance.service.AttendanceService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Attendance REST API.
 */
@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public ResponseEntity<AttendanceResponse> mark(@Valid @RequestBody AttendanceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(attendanceService.mark(request));
    }

    @GetMapping("/class/{id}")
    public ResponseEntity<List<AttendanceResponse>> classHistory(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.classHistory(id));
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<List<AttendanceResponse>> studentHistory(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.studentHistory(id));
    }

    @GetMapping("/class/{id}/stats")
    public ResponseEntity<AttendanceStatsResponse> classStats(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.classStats(id));
    }

    @GetMapping("/student/{id}/stats")
    public ResponseEntity<AttendanceStatsResponse> studentStats(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.studentStats(id));
    }
}
