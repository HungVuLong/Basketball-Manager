package com.basketballmanager.enrollment.repository;

import com.basketballmanager.enrollment.domain.ClassStudent;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Enrollment persistence gateway.
 */
public interface ClassStudentRepository extends JpaRepository<ClassStudent, Long> {
    boolean existsByTrainingClassIdAndStudentId(Long classId, Long studentId);

    long countByTrainingClassId(Long classId);

    void deleteByTrainingClassIdAndStudentId(Long classId, Long studentId);

    List<ClassStudent> findByTrainingClassId(Long classId);
}
