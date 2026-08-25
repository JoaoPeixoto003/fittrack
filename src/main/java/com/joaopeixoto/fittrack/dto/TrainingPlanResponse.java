package com.joaopeixoto.fittrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class TrainingPlanResponse {

    private Long id;
    private String name;
    private String description;
    private List<TrainingPlanExerciseResponse> exercises;
}