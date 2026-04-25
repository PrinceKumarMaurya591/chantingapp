package com.chantingapp.service;

import com.chantingapp.dto.PresetRequest;
import com.chantingapp.entity.ChantPreset;
import com.chantingapp.entity.User;
import com.chantingapp.repository.ChantPresetRepository;
import com.chantingapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PresetService {

    private final ChantPresetRepository presetRepository;
    private final UserRepository userRepository;

    @Transactional
    public ChantPreset createPreset(Long userId, PresetRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ChantPreset preset = ChantPreset.builder()
                .user(user)
                .presetName(request.getPresetName())
                .chantName(request.getChantName())
                .targetCount(request.getTargetCount())
                .isDefault(request.isDefault())
                .sortOrder(request.getSortOrder())
                .build();

        return presetRepository.save(preset);
    }

    @Transactional
    public ChantPreset updatePreset(Long userId, Long presetId, PresetRequest request) {
        ChantPreset preset = presetRepository.findByIdAndUser(presetId, userRepository.getReferenceById(userId))
                .orElseThrow(() -> new RuntimeException("Preset not found"));

        preset.setPresetName(request.getPresetName());
        preset.setChantName(request.getChantName());
        preset.setTargetCount(request.getTargetCount());
        preset.setDefault(request.isDefault());
        preset.setSortOrder(request.getSortOrder());

        return presetRepository.save(preset);
    }

    @Transactional
    public void deletePreset(Long userId, Long presetId) {
        ChantPreset preset = presetRepository.findByIdAndUser(presetId, userRepository.getReferenceById(userId))
                .orElseThrow(() -> new RuntimeException("Preset not found"));
        presetRepository.delete(preset);
    }

    public List<ChantPreset> getUserPresets(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return presetRepository.findByUserOrderBySortOrderAsc(user);
    }

    public ChantPreset getPreset(Long userId, Long presetId) {
        return presetRepository.findByIdAndUser(presetId, userRepository.getReferenceById(userId))
                .orElseThrow(() -> new RuntimeException("Preset not found"));
    }
}
