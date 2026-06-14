package com.basketballmanager.enrollment.service;

import com.basketballmanager.enrollment.domain.ClassStudent;
import com.basketballmanager.enrollment.dto.ClassStudentResponse;
import com.basketballmanager.enrollment.dto.EnrollmentRequest;
import com.basketballmanager.enrollment.repository.ClassStudentRepository;
import com.basketballmanager.shared.exception.BadRequestException;
import com.basketballmanager.shared.exception.ResourceNotFoundException;
import com.basketballmanager.student.mapper.StudentMapper;
import com.basketballmanager.student.repository.StudentRepository;
import com.basketballmanager.training.repository.TrainingClassRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Enrollment application service.
 */
@Service
public class EnrollmentService {
    private final ClassStudentRepository classStudentRepository;
    private final TrainingClassRepository classRepository;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public EnrollmentService(ClassStudentRepository classStudentRepository, TrainingClassRepository classRepository,
                             StudentRepository studentRepository, StudentMapper studentMapper) {
        this.classStudentRepository = classStudentRepository;
        this.classRepository = classRepository;
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    @Transactional
    public ClassStudentResponse addStudent(Long classId, EnrollmentRequest request) {
        var trainingClass = classRepository.findById(classId)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingClass", classId));
        var student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student", request.studentId()));
        if (classStudentRepository.existsByTrainingClassIdAndStudentId(classId, request.studentId())) {
            throw new BadRequestException("Student is already enrolled in this class");
        }
        if (classStudentRepository.countByTrainingClassId(classId) >= trainingClass.getMaxStudents()) {
            throw new BadRequestException("Class capacity has been reached");
        }
        ClassStudent enrollment = new ClassStudent();
        enrollment.setTrainingClass(trainingClass);
        enrollment.setStudent(student);
        return toResponse(classStudentRepository.save(enrollment));
    }

    @Transactional
    public void removeStudent(Long classId, Long studentId) {
        if (!classStudentRepository.existsByTrainingClassIdAndStudentId(classId, studentId)) {
            throw new ResourceNotFoundException("Enrollment", classId + "/" + studentId);
        }
        classStudentRepository.deleteByTrainingClassIdAndStudentId(classId, studentId);
    }

    @Transactional(readOnly = true)
    public List<ClassStudentResponse> listStudents(Long classId) {
        if (!classRepository.existsById(classId)) {
            throw new ResourceNotFoundException("TrainingClass", classId);
        }
        return classStudentRepository.findByTrainingClassId(classId).stream().map(this::toResponse).toList();
    }

    private ClassStudentResponse toResponse(ClassStudent enrollment) {
        return new ClassStudentResponse(
                enrollment.getId(),
                enrollment.getTrainingClass().getId(),
                studentMapper.toResponse(enrollment.getStudent()),
                enrollment.getJoinedAt()
        );
    }
}
