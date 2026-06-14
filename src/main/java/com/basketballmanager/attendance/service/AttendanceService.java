package com.basketballmanager.attendance.service;

import com.basketballmanager.attendance.domain.Attendance;
import com.basketballmanager.attendance.domain.AttendanceStatus;
import com.basketballmanager.attendance.dto.AttendanceRequest;
import com.basketballmanager.attendance.dto.AttendanceResponse;
import com.basketballmanager.attendance.dto.AttendanceStatsResponse;
import com.basketballmanager.attendance.repository.AttendanceRepository;
import com.basketballmanager.enrollment.repository.ClassStudentRepository;
import com.basketballmanager.shared.exception.BadRequestException;
import com.basketballmanager.shared.exception.ResourceNotFoundException;
import com.basketballmanager.student.repository.StudentRepository;
import com.basketballmanager.training.repository.TrainingClassRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Attendance application service.
 */
@Service
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final TrainingClassRepository classRepository;
    private final ClassStudentRepository classStudentRepository;

    public AttendanceService(AttendanceRepository attendanceRepository, StudentRepository studentRepository,
                             TrainingClassRepository classRepository, ClassStudentRepository classStudentRepository) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
        this.classRepository = classRepository;
        this.classStudentRepository = classStudentRepository;
    }

    @Transactional
    public AttendanceResponse mark(AttendanceRequest request) {
        var student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", request.studentId()));
        var trainingClass = classRepository.findById(request.classId())
                .orElseThrow(() -> new ResourceNotFoundException("TrainingClass", request.classId()));
        if (!classStudentRepository.existsByTrainingClassIdAndStudentId(request.classId(), request.studentId())) {
            throw new BadRequestException("Student must be enrolled in the class before attendance is marked");
        }
        var attendance = attendanceRepository
                .findByStudentIdAndTrainingClassIdAndAttendanceDate(request.studentId(), request.classId(), request.attendanceDate())
                .orElseGet(Attendance::new);
        attendance.setStudent(student);
        attendance.setTrainingClass(trainingClass);
        attendance.setAttendanceDate(request.attendanceDate());
        attendance.setStatus(request.status());
        return toResponse(attendanceRepository.save(attendance));
    }

    @Transactional(readOnly = true)
    public List<AttendanceResponse> classHistory(Long classId) {
        return attendanceRepository.findByTrainingClassIdOrderByAttendanceDateDesc(classId).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<AttendanceResponse> studentHistory(Long studentId) {
        return attendanceRepository.findByStudentIdOrderByAttendanceDateDesc(studentId).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public AttendanceStatsResponse classStats(Long classId) {
        return stats(status -> attendanceRepository.countByTrainingClassIdAndStatus(classId, status));
    }

    @Transactional(readOnly = true)
    public AttendanceStatsResponse studentStats(Long studentId) {
        return stats(status -> attendanceRepository.countByStudentIdAndStatus(studentId, status));
    }

    private AttendanceStatsResponse stats(java.util.function.Function<AttendanceStatus, Long> counter) {
        long present = counter.apply(AttendanceStatus.PRESENT);
        long absent = counter.apply(AttendanceStatus.ABSENT);
        long late = counter.apply(AttendanceStatus.LATE);
        return new AttendanceStatsResponse(present, absent, late, present + absent + late);
    }

    private AttendanceResponse toResponse(Attendance attendance) {
        return new AttendanceResponse(
                attendance.getId(),
                attendance.getStudent().getId(),
                attendance.getStudent().getFullName(),
                attendance.getTrainingClass().getId(),
                attendance.getTrainingClass().getClassName(),
                attendance.getAttendanceDate(),
                attendance.getStatus()
        );
    }
}
