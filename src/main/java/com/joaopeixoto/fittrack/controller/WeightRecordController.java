package com.joaopeixoto.fittrack.controller;

import com.joaopeixoto.fittrack.dto.WeightRecordRequest;
import com.joaopeixoto.fittrack.dto.WeightRecordResponse;
import com.joaopeixoto.fittrack.service.WeightRecordService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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
    public Page<WeightRecordResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").descending());

        return weightRecordService.findAllForAuthenticatedUser(pageable);
    }

    @GetMapping("/latest")
    public WeightRecordResponse findLatest() {
        return weightRecordService.findLatestForAuthenticatedUser();
    }
}