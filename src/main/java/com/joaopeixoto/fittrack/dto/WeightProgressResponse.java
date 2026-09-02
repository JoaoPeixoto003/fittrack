package com.joaopeixoto.fittrack.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class WeightProgressResponse {

    private Double currentWeight;

    private Double previousWeight;

    private Double difference;
}