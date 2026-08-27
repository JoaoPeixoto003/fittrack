package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.CardioWorkoutDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CardioWorkoutDetailsRepository
        extends JpaRepository<CardioWorkoutDetails, Long> {

    Optional<CardioWorkoutDetails> findByWorkoutId(Long workoutId);
}