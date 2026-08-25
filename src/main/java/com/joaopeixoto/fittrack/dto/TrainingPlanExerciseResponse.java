package com.joaopeixoto.fittrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TrainingPlanExerciseResponse {

    private Long exerciseId;
    private String exerciseName;
    private Integer exerciseOrder;
    private Integer targetSets;
    private Integer minReps;
    private Integer maxReps;
}