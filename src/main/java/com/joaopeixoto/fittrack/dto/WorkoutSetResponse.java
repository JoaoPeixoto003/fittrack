package com.joaopeixoto.fittrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class WorkoutSetResponse {

    private Integer setNumber;
    private Integer reps;
    private Double weight;
}