package com.joaopeixoto.fittrack.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrainingPlanExerciseRequest {

    @NotNull
    private Long exerciseId;

    @NotNull
    @Min(1)
    private Integer exerciseOrder;

    @NotNull
    @Min(1)
    private Integer targetSets;

    @NotNull
    @Min(1)
    private Integer minReps;

    @NotNull
    @Min(1)
    private Integer maxReps;
}