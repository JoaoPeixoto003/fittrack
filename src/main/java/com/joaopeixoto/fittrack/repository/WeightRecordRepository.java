package com.joaopeixoto.fittrack.repository;

import com.joaopeixoto.fittrack.entity.WeightRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WeightRecordRepository
        extends JpaRepository<WeightRecord, Long> {

    List<WeightRecord> findByUserIdOrderByDateDesc(Long userId);

    Page<WeightRecord> findByUserIdOrderByDateDesc(
            Long userId,
            Pageable pageable);

    Optional<WeightRecord> findFirstByUserIdOrderByDateDesc(Long userId);

    boolean existsByUserIdAndDate(Long userId, LocalDate date);

    List<WeightRecord> findTop2ByUserIdOrderByDateDesc(Long userId);
}