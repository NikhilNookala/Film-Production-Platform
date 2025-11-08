package com.filmproduction.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "scenes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Scene {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "scene_number", nullable = false, length = 20)
    private String sceneNumber;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 200)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "day_night", length = 10)
    private TimeOfDay dayNight;

    @Enumerated(EnumType.STRING)
    @Column(name = "int_ext", length = 10)
    private SceneType intExt;

    @Column(name = "page_count", precision = 5, scale = 2)
    private BigDecimal pageCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SceneStatus status = SceneStatus.NOT_STARTED;

    public enum TimeOfDay {
        DAY,
        NIGHT,
        SUNRISE,
        SUNSET
    }

    public enum SceneType {
        INT,
        EXT
    }

    public enum SceneStatus {
        NOT_STARTED,
        IN_PROGRESS,
        COMPLETED
    }
}
