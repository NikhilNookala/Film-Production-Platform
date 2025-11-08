package com.filmproduction.controller;

import com.filmproduction.entity.ProductionReport;
import com.filmproduction.service.ProductionReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductionReportController {

    private final ProductionReportService reportService;

    @GetMapping("/projects/{projectId}/reports")
    public ResponseEntity<List<ProductionReport>> getReportsByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(reportService.getReportsByProject(projectId));
    }

    @PostMapping("/projects/{projectId}/reports")
    public ResponseEntity<ProductionReport> createReport(@PathVariable Long projectId,
                                                          @Valid @RequestBody ProductionReport report) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reportService.createReport(projectId, report));
    }

    @PutMapping("/reports/{id}")
    public ResponseEntity<ProductionReport> updateReport(@PathVariable Long id,
                                                          @Valid @RequestBody ProductionReport report) {
        return ResponseEntity.ok(reportService.updateReport(id, report));
    }

    @DeleteMapping("/reports/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        reportService.deleteReport(id);
        return ResponseEntity.noContent().build();
    }
}
