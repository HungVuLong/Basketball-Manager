package com.basketballmanager.training.dto;

import com.basketballmanager.training.domain.ClassLevel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Training class create/update payload.
 */
public record TrainingClassRequest(
        @NotBlank @Size(max = 40) String classCode,
        @NotBlank @Size(max = 160) String className,
        Long coachId,
        @NotNull @Min(1) Integer maxStudents,
        @NotNull ClassLevel level
) {
}
