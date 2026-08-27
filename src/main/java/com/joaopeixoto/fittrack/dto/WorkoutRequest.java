package com.joaopeixoto.fittrack.dto;

import com.joaopeixoto.fittrack.entity.ActivityType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class WorkoutRequest {

    @NotBlank
    @Size(max = 120)
    private String title;

    @NotNull
    private ActivityType activityType;

    @NotNull
    private LocalDateTime date;

    @NotNull
    @Min(1)
    private Integer durationMinutes;

    @Min(1)
    @Max(10)
    private Integer rpe;

    @Size(max = 2000)
    private String notes;

    @Valid
    private CardioWorkoutRequest cardio;

    @Valid
    private List<WorkoutExerciseRequest> exercises;
}