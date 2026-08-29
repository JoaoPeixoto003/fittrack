package com.joaopeixoto.fittrack.controller;

import com.joaopeixoto.fittrack.dto.WeightRecordRequest;
import com.joaopeixoto.fittrack.dto.WeightRecordResponse;
import com.joaopeixoto.fittrack.service.WeightRecordService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weight")
@SecurityRequirement(name = "bearerAuth")
public class WeightRecordController {

    private final WeightRecordService weightRecordService;

    public WeightRecordController(
            WeightRecordService weightRecordService) {
        this.weightRecordService = weightRecordService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WeightRecordResponse create(
            @Valid @RequestBody WeightRecordRequest request) {

        return weightRecordService.create(request);
    }

    @GetMapping
    public List<WeightRecordResponse> findAll() {
        return weightRecordService.findAllForAuthenticatedUser();
    }

    @GetMapping("/latest")
    public WeightRecordResponse findLatest() {
        return weightRecordService.findLatestForAuthenticatedUser();
    }
}