package com.basketballmanager.attendance.repository;

import com.basketballmanager.attendance.domain.Attendance;
import com.basketballmanager.attendance.domain.AttendanceStatus;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Attendance persistence gateway.
 */
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Optional<Attendance> findByStudentIdAndTrainingClassIdAndAttendanceDate(Long studentId, Long classId, LocalDate date);

    List<Attendance> findByTrainingClassIdOrderByAttendanceDateDesc(Long classId);

    List<Attendance> findByStudentIdOrderByAttendanceDateDesc(Long studentId);

    long countByTrainingClassIdAndStatus(Long classId, AttendanceStatus status);

    long countByStudentIdAndStatus(Long studentId, AttendanceStatus status);
}
