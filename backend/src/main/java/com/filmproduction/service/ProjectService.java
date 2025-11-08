package com.filmproduction.service;

import com.filmproduction.dto.ProjectDashboardDTO;
import com.filmproduction.entity.*;
import com.filmproduction.repository.*;
import com.filmproduction.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final SceneRepository sceneRepository;
    private final ShotRepository shotRepository;
    private final CrewMemberRepository crewMemberRepository;
    private final LocationRepository locationRepository;
    private final EquipmentRepository equipmentRepository;

    public List<Project> getUserProjects() {
        Long userId = getCurrentUserId();
        return projectRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Project getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        validateProjectOwnership(project);
        return project;
    }

    @Transactional
    public Project createProject(Project project) {
        Long userId = getCurrentUserId();
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        project.setUser(user);
        return projectRepository.save(project);
    }

    @Transactional
    public Project updateProject(Long id, Project projectDetails) {
        Project project = getProjectById(id);
        project.setTitle(projectDetails.getTitle());
        project.setDescription(projectDetails.getDescription());
        project.setStatus(projectDetails.getStatus());
        project.setStartDate(projectDetails.getStartDate());
        project.setEndDate(projectDetails.getEndDate());
        project.setBudget(projectDetails.getBudget());
        return projectRepository.save(project);
    }

    @Transactional
    public void deleteProject(Long id) {
        Project project = getProjectById(id);
        projectRepository.delete(project);
    }

    public ProjectDashboardDTO getProjectDashboard(Long projectId) {
        Project project = getProjectById(projectId);

        List<Scene> scenes = sceneRepository.findByProjectId(projectId);
        long totalScenes = scenes.size();
        long completedScenes = scenes.stream()
                .filter(s -> s.getStatus() == Scene.SceneStatus.COMPLETED)
                .count();

        long totalShots = scenes.stream()
                .mapToLong(scene -> shotRepository.findBySceneId(scene.getId()).size())
                .sum();

        long completedShots = scenes.stream()
                .flatMap(scene -> shotRepository.findBySceneId(scene.getId()).stream())
                .filter(shot -> shot.getStatus() == Shot.ShotStatus.COMPLETED)
                .count();

        long crewCount = crewMemberRepository.findByProjectId(projectId).size();
        long locationCount = locationRepository.findByProjectId(projectId).size();
        long equipmentCount = equipmentRepository.findByProjectId(projectId).size();

        return new ProjectDashboardDTO(
                project.getId(),
                project.getTitle(),
                project.getStatus().name(),
                totalScenes,
                completedScenes,
                totalShots,
                completedShots,
                crewCount,
                locationCount,
                equipmentCount,
                project.getBudget() != null ? project.getBudget().toString() : "0",
                project.getStartDate() != null ? project.getStartDate().toString() : null,
                project.getEndDate() != null ? project.getEndDate().toString() : null
        );
    }

    private Long getCurrentUserId() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        return userDetails.getId();
    }

    private void validateProjectOwnership(Project project) {
        Long userId = getCurrentUserId();
        if (!project.getUser().getId().equals(userId)) {
            throw new RuntimeException("Access denied");
        }
    }
}
