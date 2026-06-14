package com.basketballmanager.enrollment.controller;

import com.basketballmanager.enrollment.dto.ClassStudentResponse;
import com.basketballmanager.enrollment.dto.EnrollmentRequest;
import com.basketballmanager.enrollment.service.EnrollmentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Class enrollment REST API.
 */
@RestController
@RequestMapping("/api/classes/{classId}/students")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping
    public ResponseEntity<ClassStudentResponse> addStudent(@PathVariable Long classId,
                                                           @Valid @RequestBody EnrollmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollmentService.addStudent(classId, request));
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> removeStudent(@PathVariable Long classId, @PathVariable Long studentId) {
        enrollmentService.removeStudent(classId, studentId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ClassStudentResponse>> listStudents(@PathVariable Long classId) {
        return ResponseEntity.ok(enrollmentService.listStudents(classId));
    }
}
