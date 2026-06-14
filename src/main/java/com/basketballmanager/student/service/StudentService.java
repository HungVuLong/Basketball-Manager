package com.basketballmanager.student.service;

import com.basketballmanager.shared.exception.ResourceNotFoundException;
import com.basketballmanager.student.domain.StudentStatus;
import com.basketballmanager.student.dto.StudentRequest;
import com.basketballmanager.student.dto.StudentResponse;
import com.basketballmanager.student.mapper.StudentMapper;
import com.basketballmanager.student.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Student application service.
 */
@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public Page<StudentResponse> search(String search, StudentStatus status, Pageable pageable) {
        return studentRepository.search(search, status, pageable).map(studentMapper::toResponse);
    }

    public StudentResponse get(Long id) {
        return studentMapper.toResponse(studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id)));
    }

    @Transactional
    public StudentResponse create(StudentRequest request) {
        return studentMapper.toResponse(studentRepository.save(studentMapper.toEntity(request)));
    }

    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        var student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", id));
        studentMapper.updateEntity(request, student);
        return studentMapper.toResponse(student);
    }

    @Transactional
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student", id);
        }
        studentRepository.deleteById(id);
    }
}
