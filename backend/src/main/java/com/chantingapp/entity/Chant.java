package com.chantingapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "chants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Chant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "chant_name", nullable = false, length = 100)
    private String chantName;

    @Column(name = "target_count", nullable = false)
    private int targetCount;

    @Column(name = "completed_count", nullable = false)
    private int completedCount;

    @Column(name = "duration_seconds")
    private Long durationSeconds;

    @Column(name = "notes", length = 500)
    private String notes;

    @Column(name = "chant_date", nullable = false)
    private LocalDateTime chantDate;

    @Column(name = "is_completed", nullable = false)
    private boolean isCompleted = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (chantDate == null) {
            chantDate = LocalDateTime.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
