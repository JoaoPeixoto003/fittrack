package com.joaopeixoto.fittrack.service;

import com.joaopeixoto.fittrack.dto.ExerciseRequest;
import com.joaopeixoto.fittrack.entity.Equipment;
import com.joaopeixoto.fittrack.entity.Exercise;
import com.joaopeixoto.fittrack.entity.MuscleGroup;
import com.joaopeixoto.fittrack.exception.ResourceAlreadyExistsException;
import com.joaopeixoto.fittrack.exception.ResourceNotFoundException;
import com.joaopeixoto.fittrack.repository.ExerciseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public ExerciseService(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    public Exercise create(ExerciseRequest request) {

        if (exerciseRepository.existsByNameIgnoreCase(request.getName())) {
            throw new ResourceAlreadyExistsException(
                    "Já existe um exercício com esse nome.");
        }

        Exercise exercise = new Exercise();

        exercise.setName(request.getName());
        exercise.setMuscleGroup(request.getMuscleGroup());
        exercise.setEquipment(request.getEquipment());
        exercise.setDescription(request.getDescription());

        return exerciseRepository.save(exercise);
    }

    public List<Exercise> findAll() {
        return exerciseRepository.findAll();
    }

    public Exercise findById(Long id) {
        return exerciseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Exercício não encontrado."));
    }

    public Exercise update(Long id, ExerciseRequest request) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Exercício não encontrado."));

        if (!exercise.getName().equalsIgnoreCase(request.getName())
                && exerciseRepository.existsByNameIgnoreCase(request.getName())) {

            throw new ResourceAlreadyExistsException(
                    "Já existe um exercício com esse nome.");
        }

        exercise.setName(request.getName());
        exercise.setMuscleGroup(request.getMuscleGroup());
        exercise.setEquipment(request.getEquipment());
        exercise.setDescription(request.getDescription());

        return exerciseRepository.save(exercise);
    }

    public void delete(Long id) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Exercício não encontrado."));

        exerciseRepository.delete(exercise);
    }

    public List<Exercise> search(
            String search,
            MuscleGroup muscleGroup,
            Equipment equipment) {

        if (search != null && !search.isBlank()) {
            return exerciseRepository.findByNameContainingIgnoreCase(search);
        }

        if (muscleGroup != null && equipment != null) {
            return exerciseRepository
                    .findByMuscleGroupAndEquipment(muscleGroup, equipment);
        }

        if (muscleGroup != null) {
            return exerciseRepository.findByMuscleGroup(muscleGroup);
        }

        if (equipment != null) {
            return exerciseRepository.findByEquipment(equipment);
        }

        return exerciseRepository.findAll();
    }
}