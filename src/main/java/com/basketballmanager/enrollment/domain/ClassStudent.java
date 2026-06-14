package com.basketballmanager.enrollment.domain;

import com.basketballmanager.student.domain.Student;
import com.basketballmanager.training.domain.TrainingClass;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.Instant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Student enrollment in a training class.
 */
@Entity
@Table(name = "class_students", uniqueConstraints = @UniqueConstraint(columnNames = {"class_id", "student_id"}))
@Getter
@Setter
@NoArgsConstructor
public class ClassStudent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "class_id", nullable = false)
    private TrainingClass trainingClass;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    @Column(nullable = false)
    private Instant joinedAt;

    @PrePersist
    void prePersist() {
        joinedAt = joinedAt == null ? Instant.now() : joinedAt;
    }
}
