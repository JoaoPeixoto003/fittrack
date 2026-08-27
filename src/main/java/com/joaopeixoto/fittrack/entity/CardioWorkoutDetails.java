package com.joaopeixoto.fittrack.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cardio_workout_details")
@Getter
@Setter
@NoArgsConstructor
public class CardioWorkoutDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_id", nullable = false, unique = true)
    private Workout workout;

    @Column(nullable = false)
    private Double distanceKm;

    private Double averagePace;

    private Double averageSpeed;
}