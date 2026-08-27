package com.joaopeixoto.fittrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CardioWorkoutResponse {

    private Double distanceKm;
    private Double averagePace;
    private Double averageSpeed;
}