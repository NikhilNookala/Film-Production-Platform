package com.filmproduction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProjectDashboardDTO {

    private Long projectId;
    private String projectTitle;
    private String status;
    private Long totalScenes;
    private Long completedScenes;
    private Long totalShots;
    private Long completedShots;
    private Long crewMembers;
    private Long locations;
    private Long equipment;
    private String budget;
    private String startDate;
    private String endDate;
}
