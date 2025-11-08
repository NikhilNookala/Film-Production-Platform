package com.filmproduction.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "shots")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Shot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "scene_id", nullable = false)
    private Scene scene;

    @Column(name = "shot_number", nullable = false, length = 20)
    private String shotNumber;

    @Column(name = "shot_type", length = 100)
    private String shotType; // Close-up, Wide shot, Medium shot, etc.

    @Column(name = "camera_movement", length = 100)
    private String cameraMovement; // Pan, Tilt, Dolly, Steadicam, etc.

    @Column(length = 100)
    private String lens; // 24mm, 50mm, 85mm, etc.

    @Column(length = 20)
    private String duration; // e.g., "5s", "30s"

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ShotStatus status = ShotStatus.PLANNED;

    public enum ShotStatus {
        PLANNED,
        IN_PROGRESS,
        COMPLETED,
        REJECTED
    }
}
