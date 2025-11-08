package com.filmproduction.repository;

import com.filmproduction.entity.ProductionReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductionReportRepository extends JpaRepository<ProductionReport, Long> {

    List<ProductionReport> findByProjectId(Long projectId);

    List<ProductionReport> findByProjectIdOrderByDateDesc(Long projectId);
}
