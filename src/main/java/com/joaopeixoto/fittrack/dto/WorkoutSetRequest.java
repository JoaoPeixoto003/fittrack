package com.joaopeixoto.fittrack.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkoutSetRequest {

    @NotNull
    @Min(1)
    private Integer setNumber;

    @NotNull
    @Min(1)
    private Integer reps;

    @NotNull
    @Min(0)
    private Double weight;
}