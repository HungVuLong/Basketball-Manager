package com.basketballmanager.training.domain;

import com.basketballmanager.employee.domain.Employee;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Basketball training group.
 */
@Entity
@Table(name = "training_classes")
@Getter
@Setter
@NoArgsConstructor
public class TrainingClass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 40)
    private String classCode;
    @Column(nullable = false, length = 160)
    private String className;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coach_id")
    private Employee coach;
    @Column(nullable = false)
    private Integer maxStudents;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ClassLevel level;
}
