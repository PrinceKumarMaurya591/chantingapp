package com.chantingapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChantRequest {

    @NotBlank(message = "Chant name is required")
    private String chantName;

    @NotNull(message = "Target count is required")
    @Min(value = 1, message = "Target count must be at least 1")
    private int targetCount;

    @NotNull(message = "Completed count is required")
    @Min(value = 0, message = "Completed count cannot be negative")
    private int completedCount;

    private Long durationSeconds;

    private String notes;
}
