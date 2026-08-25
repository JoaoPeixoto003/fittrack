package com.joaopeixoto.fittrack.controller;

import com.joaopeixoto.fittrack.dto.TrainingPlanRequest;
import com.joaopeixoto.fittrack.dto.TrainingPlanResponse;
import com.joaopeixoto.fittrack.entity.TrainingPlan;
import com.joaopeixoto.fittrack.service.TrainingPlanService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plans")
@SecurityRequirement(name = "bearerAuth")
public class TrainingPlanController {

    private final TrainingPlanService trainingPlanService;

    public TrainingPlanController(TrainingPlanService trainingPlanService) {
        this.trainingPlanService = trainingPlanService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TrainingPlan create(
            @Valid @RequestBody TrainingPlanRequest request) {

        return trainingPlanService.create(request);
    }

    @GetMapping
    public List<TrainingPlanResponse> findAll() {
        return trainingPlanService.findAllForAuthenticatedUser();
    }

    @GetMapping("/{id}")
    public TrainingPlanResponse findById(@PathVariable Long id) {
        return trainingPlanService.findByIdForAuthenticatedUser(id);
    }

    @PutMapping("/{id}")
    public TrainingPlan update(
            @PathVariable Long id,
            @Valid @RequestBody TrainingPlanRequest request) {

        return trainingPlanService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        trainingPlanService.delete(id);
    }
}