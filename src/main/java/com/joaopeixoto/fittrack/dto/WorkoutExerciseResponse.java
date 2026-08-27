package com.joaopeixoto.fittrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class WorkoutExerciseResponse {

    private Long exerciseId;
    private String exerciseName;
    private Integer exerciseOrder;
    private List<WorkoutSetResponse> sets;
}