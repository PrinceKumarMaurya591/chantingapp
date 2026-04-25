package com.chantingapp.controller;

import com.chantingapp.dto.ApiResponse;
import com.chantingapp.dto.ChantRequest;
import com.chantingapp.dto.ChantResponse;
import com.chantingapp.entity.User;
import com.chantingapp.service.ChantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chants")
@RequiredArgsConstructor
public class ChantController {

    private final ChantService chantService;

    @PostMapping
    public ResponseEntity<ApiResponse<ChantResponse>> createChant(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody ChantRequest request) {
        ChantResponse response = chantService.createChant(user.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Chant recorded successfully", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ChantResponse>>> getAllChants(
            @AuthenticationPrincipal User user) {
        List<ChantResponse> chants = chantService.getUserChants(user.getId());
        return ResponseEntity.ok(ApiResponse.success(chants));
    }

    @GetMapping("/today")
    public ResponseEntity<ApiResponse<List<ChantResponse>>> getTodayChants(
            @AuthenticationPrincipal User user) {
        List<ChantResponse> chants = chantService.getTodayChants(user.getId());
        return ResponseEntity.ok(ApiResponse.success(chants));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ChantResponse>> getChant(
            @AuthenticationPrincipal User user,
            @PathVariable Long id) {
        ChantResponse response = chantService.getChant(user.getId(), id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ChantResponse>> updateChant(
            @AuthenticationPrincipal User user,
            @PathVariable Long id,
            @Valid @RequestBody ChantRequest request) {
        ChantResponse response = chantService.updateChant(user.getId(), id, request);
        return ResponseEntity.ok(ApiResponse.success("Chant updated successfully", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteChant(
            @AuthenticationPrincipal User user,
            @PathVariable Long id) {
        chantService.deleteChant(user.getId(), id);
        return ResponseEntity.ok(ApiResponse.success("Chant deleted successfully", null));
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getStats(
            @AuthenticationPrincipal User user) {
        Map<String, Object> stats = chantService.getUserStats(user.getId());
        return ResponseEntity.ok(ApiResponse.success(stats));
    }
}
