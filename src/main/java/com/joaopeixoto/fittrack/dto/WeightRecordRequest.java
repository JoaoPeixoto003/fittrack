package com.joaopeixoto.fittrack.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class WeightRecordRequest {

    @NotNull
    @DecimalMin(value = "20.0")
    @DecimalMax(value = "400.0")
    private Double weight;

    @NotNull
    private LocalDate date;
}