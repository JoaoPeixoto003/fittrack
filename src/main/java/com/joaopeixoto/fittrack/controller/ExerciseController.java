package com.joaopeixoto.fittrack.controller;

import com.joaopeixoto.fittrack.dto.ExerciseRequest;
import com.joaopeixoto.fittrack.entity.Equipment;
import com.joaopeixoto.fittrack.entity.Exercise;
import com.joaopeixoto.fittrack.entity.MuscleGroup;
import com.joaopeixoto.fittrack.service.ExerciseService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exercises")
@SecurityRequirement(name = "bearerAuth")
public class ExerciseController {

    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Exercise create(@Valid @RequestBody ExerciseRequest request) {
        return exerciseService.create(request);
    }

    @GetMapping
    public List<Exercise> findAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) MuscleGroup muscleGroup,
            @RequestParam(required = false) Equipment equipment) {

        return exerciseService.search(
                search,
                muscleGroup,
                equipment);
    }

    @GetMapping("/{id}")
    public Exercise findById(@PathVariable Long id) {
        return exerciseService.findById(id);
    }

    @PutMapping("/{id}")
    public Exercise update(
            @PathVariable Long id,
            @Valid @RequestBody ExerciseRequest request) {

        return exerciseService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        exerciseService.delete(id);
    }
}