package com.basketballmanager.student.mapper;

import com.basketballmanager.student.domain.Student;
import com.basketballmanager.student.dto.StudentRequest;
import com.basketballmanager.student.dto.StudentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * Maps student DTOs and entities.
 */
@Mapper(componentModel = "spring")
public interface StudentMapper {
    Student toEntity(StudentRequest request);
    StudentResponse toResponse(Student student);
    void updateEntity(StudentRequest request, @MappingTarget Student student);
}
