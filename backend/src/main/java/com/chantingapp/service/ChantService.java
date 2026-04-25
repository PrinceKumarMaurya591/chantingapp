package com.chantingapp.service;

import com.chantingapp.dto.ChantRequest;
import com.chantingapp.dto.ChantResponse;
import com.chantingapp.entity.Chant;
import com.chantingapp.entity.User;
import com.chantingapp.repository.ChantRepository;
import com.chantingapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChantService {

    private final ChantRepository chantRepository;
    private final UserRepository userRepository;

    @Transactional
    public ChantResponse createChant(Long userId, ChantRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Chant chant = Chant.builder()
                .user(user)
                .chantName(request.getChantName())
                .targetCount(request.getTargetCount())
                .completedCount(request.getCompletedCount())
                .durationSeconds(request.getDurationSeconds())
                .notes(request.getNotes())
                .isCompleted(request.getCompletedCount() >= request.getTargetCount())
                .build();

        chant = chantRepository.save(chant);

        // Update user stats
        updateUserStats(user);

        return mapToResponse(chant);
    }

    @Transactional
    public ChantResponse updateChant(Long userId, Long chantId, ChantRequest request) {
        Chant chant = chantRepository.findByIdAndUser(chantId, userRepository.getReferenceById(userId))
                .orElseThrow(() -> new RuntimeException("Chant not found"));

        chant.setChantName(request.getChantName());
        chant.setTargetCount(request.getTargetCount());
        chant.setCompletedCount(request.getCompletedCount());
        chant.setDurationSeconds(request.getDurationSeconds());
        chant.setNotes(request.getNotes());
        chant.setCompleted(request.getCompletedCount() >= request.getTargetCount());

        chant = chantRepository.save(chant);

        // Update user stats
        updateUserStats(chant.getUser());

        return mapToResponse(chant);
    }

    @Transactional
    public void deleteChant(Long userId, Long chantId) {
        Chant chant = chantRepository.findByIdAndUser(chantId, userRepository.getReferenceById(userId))
                .orElseThrow(() -> new RuntimeException("Chant not found"));

        chantRepository.delete(chant);

        // Update user stats
        updateUserStats(chant.getUser());
    }

    public ChantResponse getChant(Long userId, Long chantId) {
        Chant chant = chantRepository.findByIdAndUser(chantId, userRepository.getReferenceById(userId))
                .orElseThrow(() -> new RuntimeException("Chant not found"));
        return mapToResponse(chant);
    }

    public List<ChantResponse> getUserChants(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return chantRepository.findByUserOrderByChantDateDesc(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ChantResponse> getTodayChants(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LocalDateTime startOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MIDNIGHT);
        LocalDateTime endOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);

        return chantRepository.findByUserAndChantDateBetweenOrderByChantDateDesc(user, startOfDay, endOfDay)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public Map<String, Object> getUserStats(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        long totalChants = chantRepository.sumCompletedCountByUser(user);
        long todayChants = chantRepository.sumCompletedCountByUserSince(
                user, LocalDateTime.of(LocalDate.now(), LocalTime.MIDNIGHT));
        long totalSessions = chantRepository.countByUser(user);

        List<Object[]> chantTotals = chantRepository.getChantNameTotalsByUser(user);
        Map<String, Long> chantBreakdown = new HashMap<>();
        for (Object[] row : chantTotals) {
            chantBreakdown.put((String) row[0], (Long) row[1]);
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalChants", totalChants);
        stats.put("todayChants", todayChants);
        stats.put("totalSessions", totalSessions);
        stats.put("currentStreak", user.getCurrentStreak());
        stats.put("longestStreak", user.getLongestStreak());
        stats.put("chantBreakdown", chantBreakdown);

        return stats;
    }

    private void updateUserStats(User user) {
        long totalChants = chantRepository.sumCompletedCountByUser(user);
        user.setTotalChantsCount(totalChants);

        // Calculate streak
        LocalDate today = LocalDate.now();
        LocalDate lastChantDate = user.getLastChantDate() != null
                ? user.getLastChantDate().toLocalDate()
                : null;

        if (lastChantDate == null || lastChantDate.isBefore(today.minusDays(1))) {
            user.setCurrentStreak(1);
        } else if (lastChantDate.equals(today.minusDays(1))) {
            user.setCurrentStreak(user.getCurrentStreak() + 1);
        }
        // If lastChantDate is today, streak stays the same

        if (user.getCurrentStreak() > user.getLongestStreak()) {
            user.setLongestStreak(user.getCurrentStreak());
        }

        user.setLastChantDate(LocalDateTime.now());
        userRepository.save(user);
    }

    private ChantResponse mapToResponse(Chant chant) {
        return ChantResponse.builder()
                .id(chant.getId())
                .chantName(chant.getChantName())
                .targetCount(chant.getTargetCount())
                .completedCount(chant.getCompletedCount())
                .durationSeconds(chant.getDurationSeconds())
                .notes(chant.getNotes())
                .chantDate(chant.getChantDate())
                .isCompleted(chant.isCompleted())
                .createdAt(chant.getCreatedAt())
                .updatedAt(chant.getUpdatedAt())
                .build();
    }
}
