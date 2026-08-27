package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {

    List<Workout> findByUserIdOrderByDateDesc(Long userId);

    Optional<Workout> findByIdAndUserId(Long id, Long userId);
}