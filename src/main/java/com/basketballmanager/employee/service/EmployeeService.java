package com.basketballmanager.employee.service;

import com.basketballmanager.employee.dto.EmployeeRequest;
import com.basketballmanager.employee.dto.EmployeeResponse;
import com.basketballmanager.employee.mapper.EmployeeMapper;
import com.basketballmanager.employee.repository.EmployeeRepository;
import com.basketballmanager.shared.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Employee application service.
 */
@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    public Page<EmployeeResponse> search(String search, Pageable pageable) {
        return employeeRepository.search(search, pageable).map(employeeMapper::toResponse);
    }

    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        return employeeMapper.toResponse(employeeRepository.save(employeeMapper.toEntity(request)));
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        var employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", id));
        employeeMapper.updateEntity(request, employee);
        return employeeMapper.toResponse(employee);
    }

    @Transactional
    public void delete(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee", id);
        }
        employeeRepository.deleteById(id);
    }
}
