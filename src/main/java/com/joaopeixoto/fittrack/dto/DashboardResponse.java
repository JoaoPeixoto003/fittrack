package com.joaopeixoto.fittrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class DashboardResponse {

    private Long totalWorkouts;

    private Double totalTrainingHours;

    private Double currentWeight;

    private Long workoutsThisWeek;

    private List<WorkoutResponse> latestWorkouts;

    private WeightProgressResponse progress;
}