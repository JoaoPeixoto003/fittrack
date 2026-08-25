package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.TrainingPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TrainingPlanRepository extends JpaRepository<TrainingPlan, Long> {

    List<TrainingPlan> findByUserId(Long userId);

    Optional<TrainingPlan> findByIdAndUserId(Long id, Long userId);
}