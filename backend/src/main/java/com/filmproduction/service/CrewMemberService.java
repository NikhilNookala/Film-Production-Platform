package com.filmproduction.service;

import com.filmproduction.entity.CrewMember;
import com.filmproduction.entity.Project;
import com.filmproduction.repository.CrewMemberRepository;
import com.filmproduction.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CrewMemberService {

    private final CrewMemberRepository crewMemberRepository;
    private final ProjectRepository projectRepository;
    private final ProjectService projectService;

    public List<CrewMember> getCrewByProject(Long projectId) {
        projectService.getProjectById(projectId); // Validates ownership
        return crewMemberRepository.findByProjectId(projectId);
    }

    @Transactional
    public CrewMember createCrewMember(Long projectId, CrewMember crewMember) {
        Project project = projectService.getProjectById(projectId);
        crewMember.setProject(project);
        return crewMemberRepository.save(crewMember);
    }

    @Transactional
    public CrewMember updateCrewMember(Long id, CrewMember crewDetails) {
        CrewMember crew = crewMemberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crew member not found"));
        projectService.getProjectById(crew.getProject().getId()); // Validates ownership

        crew.setName(crewDetails.getName());
        crew.setRole(crewDetails.getRole());
        crew.setEmail(crewDetails.getEmail());
        crew.setPhone(crewDetails.getPhone());
        crew.setNotes(crewDetails.getNotes());
        return crewMemberRepository.save(crew);
    }

    @Transactional
    public void deleteCrewMember(Long id) {
        CrewMember crew = crewMemberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Crew member not found"));
        projectService.getProjectById(crew.getProject().getId()); // Validates ownership
        crewMemberRepository.delete(crew);
    }
}
