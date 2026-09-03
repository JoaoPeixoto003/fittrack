package com.joaopeixoto.fittrack.service;

import com.joaopeixoto.fittrack.dto.CardioWorkoutRequest;
import com.joaopeixoto.fittrack.dto.WorkoutExerciseRequest;
import com.joaopeixoto.fittrack.dto.WorkoutRequest;
import com.joaopeixoto.fittrack.dto.WorkoutSetRequest;
import com.joaopeixoto.fittrack.entity.*;
import com.joaopeixoto.fittrack.exception.InvalidWorkoutException;
import com.joaopeixoto.fittrack.exception.ResourceNotFoundException;
import com.joaopeixoto.fittrack.repository.CardioWorkoutDetailsRepository;
import com.joaopeixoto.fittrack.repository.ExerciseRepository;
import com.joaopeixoto.fittrack.repository.WorkoutExerciseRepository;
import com.joaopeixoto.fittrack.repository.WorkoutRepository;
import com.joaopeixoto.fittrack.repository.WorkoutSetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.joaopeixoto.fittrack.dto.CardioWorkoutResponse;
import com.joaopeixoto.fittrack.dto.WorkoutExerciseResponse;
import com.joaopeixoto.fittrack.dto.WorkoutResponse;
import com.joaopeixoto.fittrack.dto.WorkoutSetResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final CardioWorkoutDetailsRepository cardioWorkoutDetailsRepository;
    private final WorkoutExerciseRepository workoutExerciseRepository;
    private final WorkoutSetRepository workoutSetRepository;
    private final ExerciseRepository exerciseRepository;
    private final UserService userService;

    public WorkoutService(
            WorkoutRepository workoutRepository,
            CardioWorkoutDetailsRepository cardioWorkoutDetailsRepository,
            WorkoutExerciseRepository workoutExerciseRepository,
            WorkoutSetRepository workoutSetRepository,
            ExerciseRepository exerciseRepository,
            UserService userService) {

        this.workoutRepository = workoutRepository;
        this.cardioWorkoutDetailsRepository = cardioWorkoutDetailsRepository;
        this.workoutExerciseRepository = workoutExerciseRepository;
        this.workoutSetRepository = workoutSetRepository;
        this.exerciseRepository = exerciseRepository;
        this.userService = userService;
    }

    @Transactional
    public WorkoutResponse create(WorkoutRequest request) {

        User user = userService.getAuthenticatedUser();

        validateWorkout(request);

        Workout workout = new Workout();
        workout.setUser(user);
        workout.setTitle(request.getTitle());
        workout.setActivityType(request.getActivityType());
        workout.setDate(request.getDate());
        workout.setDurationMinutes(request.getDurationMinutes());
        workout.setRpe(request.getRpe());
        workout.setNotes(request.getNotes());

        Workout savedWorkout = workoutRepository.save(workout);

        if (request.getActivityType() == ActivityType.GYM) {
            createGymDetails(savedWorkout, request);
        } else {
            createCardioDetails(savedWorkout, request.getCardio());
        }

        return toResponse(savedWorkout);
    }

    private void validateWorkout(WorkoutRequest request) {

        if (request.getActivityType() == ActivityType.GYM) {

            if (request.getExercises() == null || request.getExercises().isEmpty()) {
                throw new InvalidWorkoutException(
                        "Um treino de ginásio deve ter pelo menos um exercício.");
            }

            if (request.getCardio() != null) {
                throw new InvalidWorkoutException(
                        "Um treino de ginásio não deve ter dados de cardio.");
            }

            Set<Integer> exerciseOrders = new HashSet<>();
            Set<Long> exerciseIds = new HashSet<>();

            for (WorkoutExerciseRequest exercise : request.getExercises()) {

                if (!exerciseOrders.add(exercise.getExerciseOrder())) {
                    throw new InvalidWorkoutException(
                            "Não podem existir exercícios com a mesma ordem.");
                }

                if (!exerciseIds.add(exercise.getExerciseId())) {
                    throw new InvalidWorkoutException(
                            "O mesmo exercício não pode aparecer duas vezes no workout.");
                }

                if (exercise.getSets() == null || exercise.getSets().isEmpty()) {
                    throw new InvalidWorkoutException(
                            "Cada exercício deve ter pelo menos uma série.");
                }

                Set<Integer> setNumbers = new HashSet<>();

                for (WorkoutSetRequest set : exercise.getSets()) {

                    if (!setNumbers.add(set.getSetNumber())) {
                        throw new InvalidWorkoutException(
                                "Não podem existir séries com o mesmo número no mesmo exercício.");
                    }
                }
            }

        } else {

            if (request.getCardio() == null) {
                throw new InvalidWorkoutException(
                        "Uma atividade de cardio deve ter dados de cardio.");
            }

            if (request.getExercises() != null && !request.getExercises().isEmpty()) {
                throw new InvalidWorkoutException(
                        "Uma atividade de cardio não deve ter exercícios de ginásio.");
            }
        }
    }

    private void createCardioDetails(
            Workout workout,
            CardioWorkoutRequest request) {

        CardioWorkoutDetails details = new CardioWorkoutDetails();

        details.setWorkout(workout);
        details.setDistanceKm(request.getDistanceKm());
        details.setAveragePace(request.getAveragePace());
        details.setAverageSpeed(request.getAverageSpeed());

        cardioWorkoutDetailsRepository.save(details);
    }

    private void createGymDetails(
            Workout workout,
            WorkoutRequest request) {

        for (WorkoutExerciseRequest item : request.getExercises()) {

            Exercise exercise = exerciseRepository
                    .findById(item.getExerciseId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Exercício não encontrado: "
                                    + item.getExerciseId()));

            WorkoutExercise workoutExercise = new WorkoutExercise();
            workoutExercise.setWorkout(workout);
            workoutExercise.setExercise(exercise);
            workoutExercise.setExerciseOrder(item.getExerciseOrder());

            WorkoutExercise savedWorkoutExercise = workoutExerciseRepository.save(workoutExercise);

            if (item.getSets() != null) {

                for (WorkoutSetRequest setRequest : item.getSets()) {

                    WorkoutSet workoutSet = new WorkoutSet();

                    workoutSet.setWorkoutExercise(savedWorkoutExercise);
                    workoutSet.setSetNumber(setRequest.getSetNumber());
                    workoutSet.setReps(setRequest.getReps());
                    workoutSet.setWeight(setRequest.getWeight());

                    workoutSetRepository.save(workoutSet);
                }
            }
        }
    }

    public WorkoutResponse toResponse(Workout workout) {

        if (workout.getActivityType() == ActivityType.GYM) {

            List<WorkoutExercise> workoutExercises = workoutExerciseRepository
                    .findByWorkoutIdOrderByExerciseOrderAsc(workout.getId());

            List<WorkoutExerciseResponse> exerciseResponses = workoutExercises.stream()
                    .map(workoutExercise -> {

                        List<WorkoutSetResponse> setResponses = workoutSetRepository
                                .findByWorkoutExerciseIdOrderBySetNumberAsc(
                                        workoutExercise.getId())
                                .stream()
                                .map(set -> new WorkoutSetResponse(
                                        set.getSetNumber(),
                                        set.getReps(),
                                        set.getWeight()))
                                .toList();

                        return new WorkoutExerciseResponse(
                                workoutExercise.getExercise().getId(),
                                workoutExercise.getExercise().getName(),
                                workoutExercise.getExerciseOrder(),
                                setResponses);
                    })
                    .toList();

            return new WorkoutResponse(
                    workout.getId(),
                    workout.getTitle(),
                    workout.getActivityType(),
                    workout.getDate(),
                    workout.getDurationMinutes(),
                    workout.getRpe(),
                    workout.getNotes(),
                    null,
                    exerciseResponses);
        }

        CardioWorkoutDetails details = cardioWorkoutDetailsRepository
                .findByWorkoutId(workout.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Detalhes de cardio não encontrados."));

        CardioWorkoutResponse cardioResponse = new CardioWorkoutResponse(
                details.getDistanceKm(),
                details.getAveragePace(),
                details.getAverageSpeed());

        return new WorkoutResponse(
                workout.getId(),
                workout.getTitle(),
                workout.getActivityType(),
                workout.getDate(),
                workout.getDurationMinutes(),
                workout.getRpe(),
                workout.getNotes(),
                cardioResponse,
                null);
    }

    public List<WorkoutResponse> findAllForAuthenticatedUser() {

        User user = userService.getAuthenticatedUser();

        return workoutRepository
                .findByUserIdOrderByDateDesc(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public WorkoutResponse findByIdForAuthenticatedUser(Long id) {

        User user = userService.getAuthenticatedUser();

        Workout workout = workoutRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Workout não encontrado."));

        return toResponse(workout);
    }

    @Transactional
    public WorkoutResponse update(Long id, WorkoutRequest request) {

        User user = userService.getAuthenticatedUser();

        Workout workout = workoutRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Workout não encontrado."));

        validateWorkout(request);

        deleteWorkoutDetails(workout);

        workoutRepository.flush();

        workout.setTitle(request.getTitle());
        workout.setActivityType(request.getActivityType());
        workout.setDate(request.getDate());
        workout.setDurationMinutes(request.getDurationMinutes());
        workout.setRpe(request.getRpe());
        workout.setNotes(request.getNotes());

        Workout savedWorkout = workoutRepository.save(workout);

        if (request.getActivityType() == ActivityType.GYM) {
            createGymDetails(savedWorkout, request);
        } else {
            createCardioDetails(savedWorkout, request.getCardio());
        }

        return toResponse(savedWorkout);
    }

    private void deleteWorkoutDetails(Workout workout) {

        if (workout.getActivityType() == ActivityType.GYM) {

            List<WorkoutExercise> workoutExercises = workoutExerciseRepository
                    .findByWorkoutIdOrderByExerciseOrderAsc(
                            workout.getId());

            for (WorkoutExercise workoutExercise : workoutExercises) {
                workoutSetRepository
                        .deleteByWorkoutExerciseId(
                                workoutExercise.getId());
            }

            workoutExerciseRepository.deleteByWorkoutId(
                    workout.getId());

        } else {

            cardioWorkoutDetailsRepository
                    .findByWorkoutId(workout.getId())
                    .ifPresent(
                            cardioWorkoutDetailsRepository::delete);
        }
    }

    @Transactional
    public void delete(Long id) {

        User user = userService.getAuthenticatedUser();

        Workout workout = workoutRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Workout não encontrado."));

        deleteWorkoutDetails(workout);

        workoutRepository.flush();

        workoutRepository.delete(workout);
    }

    public Page<WorkoutResponse> findAllForAuthenticatedUser(Pageable pageable) {

        User user = userService.getAuthenticatedUser();

        return workoutRepository
                .findByUserIdOrderByDateDesc(user.getId(), pageable)
                .map(this::toResponse);
    }
}