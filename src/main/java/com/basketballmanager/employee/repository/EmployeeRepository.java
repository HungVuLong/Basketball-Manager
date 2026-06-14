package com.basketballmanager.employee.repository;

import com.basketballmanager.employee.domain.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Employee persistence gateway.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    @Query("""
            select e from Employee e
            where :search is null
               or lower(e.fullName) like lower(concat('%', :search, '%'))
               or lower(e.employeeCode) like lower(concat('%', :search, '%'))
               or lower(e.email) like lower(concat('%', :search, '%'))
            """)
    Page<Employee> search(@Param("search") String search, Pageable pageable);
}
