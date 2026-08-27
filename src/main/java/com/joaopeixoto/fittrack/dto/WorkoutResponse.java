package com.joaopeixoto.fittrack.dto;

import com.joaopeixoto.fittrack.entity.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@AllArgsConstructor
public class WorkoutResponse {

    private Long id;
    private String title;
    private ActivityType activityType;
    private LocalDateTime date;
    private Integer durationMinutes;
    private Integer rpe;
    private String notes;

    private CardioWorkoutResponse cardio;
    private List<WorkoutExerciseResponse> exercises;
}