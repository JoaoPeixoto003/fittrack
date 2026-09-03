package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {

        List<Workout> findByUserIdOrderByDateDesc(Long userId);

        Optional<Workout> findByIdAndUserId(Long id, Long userId);

        long countByUserId(Long userId);

        long countByUserIdAndDateBetween(
                        Long userId,
                        LocalDateTime start,
                        LocalDateTime end);

        List<Workout> findTop5ByUserIdOrderByDateDesc(Long userId);

        @Query("""
                        SELECT COALESCE(SUM(w.durationMinutes), 0)
                        FROM Workout w
                        WHERE w.user.id = :userId
                        """)
        Long sumDurationMinutesByUserId(
                        @Param("userId") Long userId);

        Page<Workout> findByUserIdOrderByDateDesc(
                        Long userId,
                        Pageable pageable);
}