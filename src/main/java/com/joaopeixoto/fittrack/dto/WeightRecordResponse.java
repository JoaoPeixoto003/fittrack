package com.joaopeixoto.fittrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class WeightRecordResponse {

    private Long id;
    private Double weight;
    private LocalDate date;
}