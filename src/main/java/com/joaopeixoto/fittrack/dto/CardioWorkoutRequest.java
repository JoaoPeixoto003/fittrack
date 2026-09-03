package com.joaopeixoto.fittrack.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CardioWorkoutRequest {

    @NotNull
    @DecimalMin(value = "0.01", message = "A distância deve ser superior a 0.")
    private Double distanceKm;

    private Double averagePace;

    private Double averageSpeed;
}