package com.basketballmanager.training.repository;

import com.basketballmanager.training.domain.TrainingClass;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * Training class persistence gateway.
 */
public interface TrainingClassRepository extends JpaRepository<TrainingClass, Long> {
    @Query("""
            select c from TrainingClass c
            where :search is null
               or lower(c.className) like lower(concat('%', :search, '%'))
               or lower(c.classCode) like lower(concat('%', :search, '%'))
            """)
    Page<TrainingClass> search(@Param("search") String search, Pageable pageable);
}
