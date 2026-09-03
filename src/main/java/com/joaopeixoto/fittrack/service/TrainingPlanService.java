package com.joaopeixoto.fittrack.service;

import com.joaopeixoto.fittrack.dto.TrainingPlanExerciseRequest;
import com.joaopeixoto.fittrack.dto.TrainingPlanRequest;
import com.joaopeixoto.fittrack.entity.Exercise;
import com.joaopeixoto.fittrack.entity.TrainingPlan;
import com.joaopeixoto.fittrack.entity.TrainingPlanExercise;
import com.joaopeixoto.fittrack.entity.User;
import com.joaopeixoto.fittrack.exception.InvalidTrainingPlanException;
import com.joaopeixoto.fittrack.exception.ResourceNotFoundException;
import com.joaopeixoto.fittrack.repository.ExerciseRepository;
import com.joaopeixoto.fittrack.repository.TrainingPlanExerciseRepository;
import com.joaopeixoto.fittrack.repository.TrainingPlanRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Set;
import com.joaopeixoto.fittrack.dto.TrainingPlanExerciseResponse;
import com.joaopeixoto.fittrack.dto.TrainingPlanResponse;

@Service
public class TrainingPlanService {

    private final TrainingPlanRepository trainingPlanRepository;
    private final TrainingPlanExerciseRepository trainingPlanExerciseRepository;
    private final ExerciseRepository exerciseRepository;
    private final UserService userService;

    public TrainingPlanService(
            TrainingPlanRepository trainingPlanRepository,
            TrainingPlanExerciseRepository trainingPlanExerciseRepository,
            ExerciseRepository exerciseRepository,
            UserService userService) {

        this.trainingPlanRepository = trainingPlanRepository;
        this.trainingPlanExerciseRepository = trainingPlanExerciseRepository;
        this.exerciseRepository = exerciseRepository;
        this.userService = userService;
    }

    public TrainingPlanResponse create(TrainingPlanRequest request) {

        validateExercises(request.getExercises());

        User user = userService.getAuthenticatedUser();

        TrainingPlan plan = new TrainingPlan();
        plan.setName(request.getName());
        plan.setDescription(request.getDescription());
        plan.setUser(user);

        TrainingPlan savedPlan = trainingPlanRepository.save(plan);

        if (request.getExercises() != null) {

            for (TrainingPlanExerciseRequest item : request.getExercises()) {

                Exercise exercise = exerciseRepository.findById(item.getExerciseId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Exercício não encontrado: " + item.getExerciseId()));

                TrainingPlanExercise planExercise = new TrainingPlanExercise();

                planExercise.setTrainingPlan(savedPlan);
                planExercise.setExercise(exercise);
                planExercise.setExerciseOrder(item.getExerciseOrder());
                planExercise.setTargetSets(item.getTargetSets());
                planExercise.setMinReps(item.getMinReps());
                planExercise.setMaxReps(item.getMaxReps());

                trainingPlanExerciseRepository.save(planExercise);
            }
        }

        return toResponse(savedPlan);
    }

    public List<TrainingPlanResponse> findAllForAuthenticatedUser() {

        User user = userService.getAuthenticatedUser();

        return trainingPlanRepository
                .findByUserId(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TrainingPlanResponse findByIdForAuthenticatedUser(Long id) {

        User user = userService.getAuthenticatedUser();

        TrainingPlan plan = trainingPlanRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Plano de treino não encontrado."));

        return toResponse(plan);
    }

    @Transactional
    public TrainingPlanResponse update(Long id, TrainingPlanRequest request) {

        validateExercises(request.getExercises());

        User user = userService.getAuthenticatedUser();

        TrainingPlan plan = trainingPlanRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Plano de treino não encontrado."));

        plan.setName(request.getName());
        plan.setDescription(request.getDescription());

        trainingPlanExerciseRepository.deleteByTrainingPlanId(plan.getId());

        if (request.getExercises() != null) {

            for (TrainingPlanExerciseRequest item : request.getExercises()) {

                Exercise exercise = exerciseRepository
                        .findById(item.getExerciseId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Exercício não encontrado: "
                                        + item.getExerciseId()));

                TrainingPlanExercise planExercise = new TrainingPlanExercise();

                planExercise.setTrainingPlan(plan);
                planExercise.setExercise(exercise);
                planExercise.setExerciseOrder(item.getExerciseOrder());
                planExercise.setTargetSets(item.getTargetSets());
                planExercise.setMinReps(item.getMinReps());
                planExercise.setMaxReps(item.getMaxReps());

                trainingPlanExerciseRepository.save(planExercise);
            }
        }

        TrainingPlan savedPlan = trainingPlanRepository.save(plan);

        return toResponse(savedPlan);
    }

    @Transactional
    public void delete(Long id) {

        User user = userService.getAuthenticatedUser();

        TrainingPlan plan = trainingPlanRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Plano de treino não encontrado."));

        trainingPlanExerciseRepository.deleteByTrainingPlanId(plan.getId());

        trainingPlanRepository.delete(plan);
    }

    private void validateExercises(
            List<TrainingPlanExerciseRequest> exercises) {

        if (exercises == null) {
            return;
        }

        Set<Integer> orders = new HashSet<>();
        Set<Long> exerciseIds = new HashSet<>();

        for (TrainingPlanExerciseRequest item : exercises) {

            if (item.getMinReps() > item.getMaxReps()) {
                throw new InvalidTrainingPlanException(
                        "minReps não pode ser superior a maxReps.");
            }

            if (!orders.add(item.getExerciseOrder())) {
                throw new InvalidTrainingPlanException(
                        "Não podem existir exercícios com a mesma ordem.");
            }

            if (!exerciseIds.add(item.getExerciseId())) {
                throw new InvalidTrainingPlanException(
                        "O mesmo exercício não pode aparecer duas vezes no plano.");
            }
        }
    }

    private TrainingPlanResponse toResponse(TrainingPlan plan) {

        List<TrainingPlanExercise> planExercises = trainingPlanExerciseRepository
                .findByTrainingPlanIdOrderByExerciseOrderAsc(plan.getId());

        List<TrainingPlanExerciseResponse> exercises = planExercises.stream()
                .map(item -> new TrainingPlanExerciseResponse(
                        item.getExercise().getId(),
                        item.getExercise().getName(),
                        item.getExerciseOrder(),
                        item.getTargetSets(),
                        item.getMinReps(),
                        item.getMaxReps()))
                .toList();

        return new TrainingPlanResponse(
                plan.getId(),
                plan.getName(),
                plan.getDescription(),
                exercises);
    }
}