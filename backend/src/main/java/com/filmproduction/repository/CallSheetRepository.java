package com.filmproduction.repository;

import com.filmproduction.entity.CallSheet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CallSheetRepository extends JpaRepository<CallSheet, Long> {

    List<CallSheet> findByProjectId(Long projectId);

    List<CallSheet> findByProjectIdOrderByShootDateDesc(Long projectId);
}
