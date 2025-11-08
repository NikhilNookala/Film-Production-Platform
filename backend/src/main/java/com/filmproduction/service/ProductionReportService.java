package com.filmproduction.service;

import com.filmproduction.entity.ProductionReport;
import com.filmproduction.entity.Project;
import com.filmproduction.repository.ProductionReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductionReportService {

    private final ProductionReportRepository reportRepository;
    private final ProjectService projectService;

    public List<ProductionReport> getReportsByProject(Long projectId) {
        projectService.getProjectById(projectId); // Validates ownership
        return reportRepository.findByProjectIdOrderByDateDesc(projectId);
    }

    @Transactional
    public ProductionReport createReport(Long projectId, ProductionReport report) {
        Project project = projectService.getProjectById(projectId);
        report.setProject(project);
        return reportRepository.save(report);
    }

    @Transactional
    public ProductionReport updateReport(Long id, ProductionReport reportDetails) {
        ProductionReport report = reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Production report not found"));
        projectService.getProjectById(report.getProject().getId()); // Validates ownership

        report.setDate(reportDetails.getDate());
        report.setScenesShot(reportDetails.getScenesShot());
        report.setTotalShots(reportDetails.getTotalShots());
        report.setIssues(reportDetails.getIssues());
        report.setNotes(reportDetails.getNotes());
        return reportRepository.save(report);
    }

    @Transactional
    public void deleteReport(Long id) {
        ProductionReport report = reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Production report not found"));
        projectService.getProjectById(report.getProject().getId()); // Validates ownership
        reportRepository.delete(report);
    }
}
