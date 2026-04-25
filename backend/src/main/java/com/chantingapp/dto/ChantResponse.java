package com.chantingapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChantResponse {

    private Long id;
    private String chantName;
    private int targetCount;
    private int completedCount;
    private Long durationSeconds;
    private String notes;
    private LocalDateTime chantDate;
    private boolean isCompleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
