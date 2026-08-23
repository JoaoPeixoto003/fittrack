package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.Equipment;
import com.joaopeixoto.fittrack.entity.Exercise;
import com.joaopeixoto.fittrack.entity.MuscleGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    boolean existsByNameIgnoreCase(String name);

    Optional<Exercise> findByNameIgnoreCase(String name);

    List<Exercise> findByMuscleGroup(MuscleGroup muscleGroup);

    List<Exercise> findByEquipment(Equipment equipment);

    List<Exercise> findByMuscleGroupAndEquipment(
            MuscleGroup muscleGroup,
            Equipment equipment);

    List<Exercise> findByNameContainingIgnoreCase(String name);

}