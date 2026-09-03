package com.joaopeixoto.fittrack.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class WorkoutExerciseRequest {

    @NotNull
    private Long exerciseId;

    @NotNull
    @Min(1)
    private Integer exerciseOrder;

    @NotNull
    @Valid
    private List<WorkoutSetRequest> sets;
}