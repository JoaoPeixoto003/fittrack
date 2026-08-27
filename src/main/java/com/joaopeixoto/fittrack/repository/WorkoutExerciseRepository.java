package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.WorkoutExercise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutExerciseRepository
        extends JpaRepository<WorkoutExercise, Long> {

    List<WorkoutExercise> findByWorkoutIdOrderByExerciseOrderAsc(Long workoutId);

    void deleteByWorkoutId(Long workoutId);
}