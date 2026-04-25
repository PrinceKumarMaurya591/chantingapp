package com.chantingapp.controller;

import com.chantingapp.dto.ApiResponse;
import com.chantingapp.dto.PresetRequest;
import com.chantingapp.entity.ChantPreset;
import com.chantingapp.entity.User;
import com.chantingapp.service.PresetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/presets")
@RequiredArgsConstructor
public class PresetController {

    private final PresetService presetService;

    @PostMapping
    public ResponseEntity<ApiResponse<ChantPreset>> createPreset(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody PresetRequest request) {
        ChantPreset preset = presetService.createPreset(user.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Preset created successfully", preset));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ChantPreset>>> getAllPresets(
            @AuthenticationPrincipal User user) {
        List<ChantPreset> presets = presetService.getUserPresets(user.getId());
        return ResponseEntity.ok(ApiResponse.success(presets));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ChantPreset>> getPreset(
            @AuthenticationPrincipal User user,
            @PathVariable Long id) {
        ChantPreset preset = presetService.getPreset(user.getId(), id);
        return ResponseEntity.ok(ApiResponse.success(preset));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ChantPreset>> updatePreset(
            @AuthenticationPrincipal User user,
            @PathVariable Long id,
            @Valid @RequestBody PresetRequest request) {
        ChantPreset preset = presetService.updatePreset(user.getId(), id, request);
        return ResponseEntity.ok(ApiResponse.success("Preset updated successfully", preset));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePreset(
            @AuthenticationPrincipal User user,
            @PathVariable Long id) {
        presetService.deletePreset(user.getId(), id);
        return ResponseEntity.ok(ApiResponse.success("Preset deleted successfully", null));
    }
}
