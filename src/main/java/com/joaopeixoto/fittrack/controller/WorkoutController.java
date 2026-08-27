package com.joaopeixoto.fittrack.controller;

import com.joaopeixoto.fittrack.dto.WorkoutRequest;
import com.joaopeixoto.fittrack.entity.Workout;
import com.joaopeixoto.fittrack.service.WorkoutService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.joaopeixoto.fittrack.dto.WorkoutResponse;

import java.util.List;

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
    public Workout create(
            @Valid @RequestBody WorkoutRequest request) {

        return workoutService.create(request);
    }

    @GetMapping
    public List<WorkoutResponse> findAll() {
        return workoutService.findAllForAuthenticatedUser();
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