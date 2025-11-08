package com.filmproduction.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "call_sheets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CallSheet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "shoot_date", nullable = false)
    private LocalDate shootDate;

    @Column(name = "call_time", nullable = false)
    private LocalTime callTime;

    @Column(nullable = false, length = 500)
    private String location;

    @Column(length = 100)
    private String weather;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "crew_call")
    private LocalTime crewCall;

    @Column(name = "cast_call")
    private LocalTime castCall;
}
