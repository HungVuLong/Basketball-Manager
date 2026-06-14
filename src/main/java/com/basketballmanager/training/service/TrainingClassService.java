package com.basketballmanager.training.service;

import com.basketballmanager.employee.mapper.EmployeeMapper;
import com.basketballmanager.employee.repository.EmployeeRepository;
import com.basketballmanager.enrollment.repository.ClassStudentRepository;
import com.basketballmanager.shared.domain.UserRole;
import com.basketballmanager.shared.exception.BadRequestException;
import com.basketballmanager.shared.exception.ResourceNotFoundException;
import com.basketballmanager.training.domain.TrainingClass;
import com.basketballmanager.training.dto.TrainingClassRequest;
import com.basketballmanager.training.dto.TrainingClassResponse;
import com.basketballmanager.training.repository.TrainingClassRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Training class application service.
 */
@Service
public class TrainingClassService {
    private final TrainingClassRepository classRepository;
    private final EmployeeRepository employeeRepository;
    private final ClassStudentRepository classStudentRepository;
    private final EmployeeMapper employeeMapper;

    public TrainingClassService(TrainingClassRepository classRepository, EmployeeRepository employeeRepository,
                                ClassStudentRepository classStudentRepository, EmployeeMapper employeeMapper) {
        this.classRepository = classRepository;
        this.employeeRepository = employeeRepository;
        this.classStudentRepository = classStudentRepository;
        this.employeeMapper = employeeMapper;
    }

    @Transactional(readOnly = true)
    public Page<TrainingClassResponse> search(String search, Pageable pageable) {
        return classRepository.search(search, pageable).map(this::toResponse);
    }

    @Transactional
    public TrainingClassResponse create(TrainingClassRequest request) {
        TrainingClass trainingClass = new TrainingClass();
        apply(request, trainingClass);
        return toResponse(classRepository.save(trainingClass));
    }

    @Transactional
    public TrainingClassResponse update(Long id, TrainingClassRequest request) {
        TrainingClass trainingClass = classRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TrainingClass", id));
        long enrolled = classStudentRepository.countByTrainingClassId(id);
        if (request.maxStudents() < enrolled) {
            throw new BadRequestException("Class capacity cannot be lower than current enrollment");
        }
        apply(request, trainingClass);
        return toResponse(trainingClass);
    }

    @Transactional
    public void delete(Long id) {
        if (!classRepository.existsById(id)) {
            throw new ResourceNotFoundException("TrainingClass", id);
        }
        classRepository.deleteById(id);
    }

    private void apply(TrainingClassRequest request, TrainingClass trainingClass) {
        trainingClass.setClassCode(request.classCode());
        trainingClass.setClassName(request.className());
        trainingClass.setMaxStudents(request.maxStudents());
        trainingClass.setLevel(request.level());
        if (request.coachId() == null) {
            trainingClass.setCoach(null);
            return;
        }
        var coach = employeeRepository.findById(request.coachId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee", request.coachId()));
        if (coach.getRole() != UserRole.COACH) {
            throw new BadRequestException("Assigned employee must have COACH role");
        }
        trainingClass.setCoach(coach);
    }

    private TrainingClassResponse toResponse(TrainingClass trainingClass) {
        return new TrainingClassResponse(
                trainingClass.getId(),
                trainingClass.getClassCode(),
                trainingClass.getClassName(),
                trainingClass.getCoach() == null ? null : employeeMapper.toResponse(trainingClass.getCoach()),
                trainingClass.getMaxStudents(),
                trainingClass.getLevel(),
                classStudentRepository.countByTrainingClassId(trainingClass.getId())
        );
    }
}
