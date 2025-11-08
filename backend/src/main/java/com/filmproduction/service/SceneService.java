package com.filmproduction.service;

import com.filmproduction.entity.Project;
import com.filmproduction.entity.Scene;
import com.filmproduction.repository.SceneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SceneService {

    private final SceneRepository sceneRepository;
    private final ProjectService projectService;

    public List<Scene> getScenesByProject(Long projectId) {
        projectService.getProjectById(projectId); // Validates ownership
        return sceneRepository.findByProjectIdOrderBySceneNumber(projectId);
    }

    @Transactional
    public Scene createScene(Long projectId, Scene scene) {
        Project project = projectService.getProjectById(projectId);
        scene.setProject(project);
        return sceneRepository.save(scene);
    }

    @Transactional
    public Scene updateScene(Long id, Scene sceneDetails) {
        Scene scene = sceneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scene not found"));
        projectService.getProjectById(scene.getProject().getId()); // Validates ownership

        scene.setSceneNumber(sceneDetails.getSceneNumber());
        scene.setTitle(sceneDetails.getTitle());
        scene.setDescription(sceneDetails.getDescription());
        scene.setLocation(sceneDetails.getLocation());
        scene.setDayNight(sceneDetails.getDayNight());
        scene.setIntExt(sceneDetails.getIntExt());
        scene.setPageCount(sceneDetails.getPageCount());
        scene.setStatus(sceneDetails.getStatus());
        return sceneRepository.save(scene);
    }

    @Transactional
    public void deleteScene(Long id) {
        Scene scene = sceneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scene not found"));
        projectService.getProjectById(scene.getProject().getId()); // Validates ownership
        sceneRepository.delete(scene);
    }
}
