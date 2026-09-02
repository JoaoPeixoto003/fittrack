package com.joaopeixoto.fittrack.service;

import com.joaopeixoto.fittrack.dto.DashboardResponse;
import com.joaopeixoto.fittrack.dto.WeightProgressResponse;
import com.joaopeixoto.fittrack.dto.WorkoutResponse;
import com.joaopeixoto.fittrack.entity.User;
import com.joaopeixoto.fittrack.entity.WeightRecord;
import com.joaopeixoto.fittrack.repository.WeightRecordRepository;
import com.joaopeixoto.fittrack.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class DashboardService {

    private final WorkoutRepository workoutRepository;
    private final WeightRecordRepository weightRecordRepository;
    private final UserService userService;
    private final WorkoutService workoutService;

    public DashboardService(
            WorkoutRepository workoutRepository,
            WeightRecordRepository weightRecordRepository,
            UserService userService,
            WorkoutService workoutService) {

        this.workoutRepository = workoutRepository;
        this.weightRecordRepository = weightRecordRepository;
        this.userService = userService;
        this.workoutService = workoutService;
    }

    public DashboardResponse getDashboard() {

        User user = userService.getAuthenticatedUser();

        Long totalWorkouts = workoutRepository.countByUserId(user.getId());

        Long totalMinutes = workoutRepository.sumDurationMinutesByUserId(user.getId());

        Double totalTrainingHours = Math.round((totalMinutes / 60.0) * 10.0) / 10.0;

        LocalDate today = LocalDate.now();

        LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);

        LocalDate endOfWeek = today.with(DayOfWeek.SUNDAY);

        LocalDateTime start = startOfWeek.atStartOfDay();

        LocalDateTime end = endOfWeek.atTime(LocalTime.MAX);

        Long workoutsThisWeek = workoutRepository.countByUserIdAndDateBetween(
                user.getId(),
                start,
                end);

        List<WorkoutResponse> latestWorkouts = workoutRepository
                .findTop5ByUserIdOrderByDateDesc(user.getId())
                .stream()
                .map(workoutService::toResponse)
                .toList();

        List<WeightRecord> weights = weightRecordRepository
                .findTop2ByUserIdOrderByDateDesc(user.getId());

        Double currentWeight = null;
        WeightProgressResponse progress = null;

        if (!weights.isEmpty()) {

            currentWeight = weights.get(0).getWeight();

            Double previousWeight = weights.size() > 1
                    ? weights.get(1).getWeight()
                    : null;

            Double difference = previousWeight != null
                    ? Math.round((currentWeight - previousWeight) * 10.0) / 10.0
                    : null;

            progress = new WeightProgressResponse(
                    currentWeight,
                    previousWeight,
                    difference);
        }

        return new DashboardResponse(
                totalWorkouts,
                totalTrainingHours,
                currentWeight,
                workoutsThisWeek,
                latestWorkouts,
                progress);
    }
}