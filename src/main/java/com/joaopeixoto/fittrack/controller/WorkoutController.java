package com.joaopeixoto.fittrack.controller;

import com.joaopeixoto.fittrack.dto.WorkoutRequest;
import com.joaopeixoto.fittrack.dto.WorkoutResponse;
import com.joaopeixoto.fittrack.service.WorkoutService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/api/workouts")
@SecurityRequirement(name = "bearerAuth")
public class WorkoutController {

    private final WorkoutService workoutService;

    public WorkoutController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WorkoutResponse create(
            @Valid @RequestBody WorkoutRequest request) {

        return workoutService.create(request);
    }

    @GetMapping
    public Page<WorkoutResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("date").descending());

        return workoutService.findAllForAuthenticatedUser(pageable);
    }

    @GetMapping("/{id}")
    public WorkoutResponse findById(@PathVariable Long id) {
        return workoutService.findByIdForAuthenticatedUser(id);
    }

    @PutMapping("/{id}")
    public WorkoutResponse update(
            @PathVariable Long id,
            @Valid @RequestBody WorkoutRequest request) {

        return workoutService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        workoutService.delete(id);
    }
}