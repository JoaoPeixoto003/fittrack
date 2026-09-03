package com.joaopeixoto.fittrack.service;

import com.joaopeixoto.fittrack.dto.WeightRecordRequest;
import com.joaopeixoto.fittrack.dto.WeightRecordResponse;
import com.joaopeixoto.fittrack.entity.User;
import com.joaopeixoto.fittrack.entity.WeightRecord;
import com.joaopeixoto.fittrack.exception.InvalidWeightRecordException;
import com.joaopeixoto.fittrack.exception.ResourceNotFoundException;
import com.joaopeixoto.fittrack.repository.WeightRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;
import java.util.List;

@Service
public class WeightRecordService {

    private final WeightRecordRepository weightRecordRepository;
    private final UserService userService;

    public WeightRecordService(
            WeightRecordRepository weightRecordRepository,
            UserService userService) {

        this.weightRecordRepository = weightRecordRepository;
        this.userService = userService;
    }

    public WeightRecordResponse create(WeightRecordRequest request) {

        User user = userService.getAuthenticatedUser();

        if (request.getDate().isAfter(LocalDate.now())) {
            throw new InvalidWeightRecordException(
                    "A data do registo de peso não pode estar no futuro.");
        }

        if (weightRecordRepository.existsByUserIdAndDate(
                user.getId(),
                request.getDate())) {

            throw new InvalidWeightRecordException(
                    "Já existe um registo de peso para esta data.");
        }

        WeightRecord record = new WeightRecord();

        record.setUser(user);
        record.setWeight(request.getWeight());
        record.setDate(request.getDate());

        WeightRecord savedRecord = weightRecordRepository.save(record);

        return toResponse(savedRecord);
    }

    public List<WeightRecordResponse> findAllForAuthenticatedUser() {

        User user = userService.getAuthenticatedUser();

        return weightRecordRepository
                .findByUserIdOrderByDateDesc(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public WeightRecordResponse findLatestForAuthenticatedUser() {

        User user = userService.getAuthenticatedUser();

        WeightRecord record = weightRecordRepository
                .findFirstByUserIdOrderByDateDesc(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Nenhum registo de peso encontrado."));

        return toResponse(record);
    }

    private WeightRecordResponse toResponse(
            WeightRecord record) {

        return new WeightRecordResponse(
                record.getId(),
                record.getWeight(),
                record.getDate());
    }

    public Page<WeightRecordResponse> findAllForAuthenticatedUser(Pageable pageable) {

        User user = userService.getAuthenticatedUser();

        return weightRecordRepository
                .findByUserIdOrderByDateDesc(user.getId(), pageable)
                .map(this::toResponse);
    }
}