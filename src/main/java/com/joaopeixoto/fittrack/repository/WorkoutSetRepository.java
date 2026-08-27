package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.WorkoutSet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutSetRepository extends JpaRepository<WorkoutSet, Long> {

    List<WorkoutSet> findByWorkoutExerciseIdOrderBySetNumberAsc(Long workoutExerciseId);

    void deleteByWorkoutExerciseId(Long workoutExerciseId);
}