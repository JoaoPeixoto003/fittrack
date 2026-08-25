package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.TrainingPlanExercise;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainingPlanExerciseRepository
        extends JpaRepository<TrainingPlanExercise, Long> {

    List<TrainingPlanExercise> findByTrainingPlanIdOrderByExerciseOrderAsc(Long trainingPlanId);

    void deleteByTrainingPlanId(Long trainingPlanId);
}