package com.basketballmanager.employee.mapper;

import com.basketballmanager.employee.domain.Employee;
import com.basketballmanager.employee.dto.EmployeeRequest;
import com.basketballmanager.employee.dto.EmployeeResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * Maps employee DTOs and entities.
 */
@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    Employee toEntity(EmployeeRequest request);
    EmployeeResponse toResponse(Employee employee);
    void updateEntity(EmployeeRequest request, @MappingTarget Employee employee);
}
