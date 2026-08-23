package com.joaopeixoto.fittrack.dto;

import com.joaopeixoto.fittrack.entity.Equipment;
import com.joaopeixoto.fittrack.entity.MuscleGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExerciseRequest {

    @NotBlank
    @Size(max = 120)
    private String name;

    @NotNull
    private MuscleGroup muscleGroup;

    @NotNull
    private Equipment equipment;

    @Size(max = 1000)
    private String description;
}