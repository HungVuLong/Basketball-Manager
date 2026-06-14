package com.basketballmanager.student.repository;

import com.basketballmanager.student.domain.Student;
import com.basketballmanager.student.domain.StudentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Student persistence gateway.
 */
public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("""
            select s from Student s
            where (:status is null or s.status = :status)
              and (:search is null or lower(s.fullName) like lower(concat('%', :search, '%'))
                   or lower(s.code) like lower(concat('%', :search, '%')))
            """)
    Page<Student> search(@Param("search") String search, @Param("status") StudentStatus status, Pageable pageable);
}
