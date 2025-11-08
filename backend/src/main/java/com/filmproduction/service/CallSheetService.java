package com.filmproduction.service;

import com.filmproduction.entity.CallSheet;
import com.filmproduction.entity.Project;
import com.filmproduction.repository.CallSheetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CallSheetService {

    private final CallSheetRepository callSheetRepository;
    private final ProjectService projectService;

    public List<CallSheet> getCallSheetsByProject(Long projectId) {
        projectService.getProjectById(projectId); // Validates ownership
        return callSheetRepository.findByProjectIdOrderByShootDateDesc(projectId);
    }

    public CallSheet getCallSheetById(Long id) {
        CallSheet callSheet = callSheetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Call sheet not found"));
        projectService.getProjectById(callSheet.getProject().getId()); // Validates ownership
        return callSheet;
    }

    @Transactional
    public CallSheet createCallSheet(Long projectId, CallSheet callSheet) {
        Project project = projectService.getProjectById(projectId);
        callSheet.setProject(project);
        return callSheetRepository.save(callSheet);
    }

    @Transactional
    public CallSheet updateCallSheet(Long id, CallSheet callSheetDetails) {
        CallSheet callSheet = callSheetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Call sheet not found"));
        projectService.getProjectById(callSheet.getProject().getId()); // Validates ownership

        callSheet.setShootDate(callSheetDetails.getShootDate());
        callSheet.setCallTime(callSheetDetails.getCallTime());
        callSheet.setLocation(callSheetDetails.getLocation());
        callSheet.setWeather(callSheetDetails.getWeather());
        callSheet.setNotes(callSheetDetails.getNotes());
        callSheet.setCrewCall(callSheetDetails.getCrewCall());
        callSheet.setCastCall(callSheetDetails.getCastCall());
        return callSheetRepository.save(callSheet);
    }

    @Transactional
    public void deleteCallSheet(Long id) {
        CallSheet callSheet = callSheetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Call sheet not found"));
        projectService.getProjectById(callSheet.getProject().getId()); // Validates ownership
        callSheetRepository.delete(callSheet);
    }
}
