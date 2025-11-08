package com.filmproduction.service;

import com.filmproduction.entity.Scene;
import com.filmproduction.entity.Shot;
import com.filmproduction.repository.SceneRepository;
import com.filmproduction.repository.ShotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShotService {

    private final ShotRepository shotRepository;
    private final SceneRepository sceneRepository;
    private final ProjectService projectService;

    public List<Shot> getShotsByScene(Long sceneId) {
        Scene scene = sceneRepository.findById(sceneId)
                .orElseThrow(() -> new RuntimeException("Scene not found"));
        projectService.getProjectById(scene.getProject().getId()); // Validates ownership
        return shotRepository.findBySceneIdOrderByShotNumber(sceneId);
    }

    @Transactional
    public Shot createShot(Long sceneId, Shot shot) {
        Scene scene = sceneRepository.findById(sceneId)
                .orElseThrow(() -> new RuntimeException("Scene not found"));
        projectService.getProjectById(scene.getProject().getId()); // Validates ownership
        shot.setScene(scene);
        return shotRepository.save(shot);
    }

    @Transactional
    public Shot updateShot(Long id, Shot shotDetails) {
        Shot shot = shotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shot not found"));
        Scene scene = shot.getScene();
        projectService.getProjectById(scene.getProject().getId()); // Validates ownership

        shot.setShotNumber(shotDetails.getShotNumber());
        shot.setShotType(shotDetails.getShotType());
        shot.setCameraMovement(shotDetails.getCameraMovement());
        shot.setLens(shotDetails.getLens());
        shot.setDuration(shotDetails.getDuration());
        shot.setNotes(shotDetails.getNotes());
        shot.setStatus(shotDetails.getStatus());
        return shotRepository.save(shot);
    }

    @Transactional
    public void deleteShot(Long id) {
        Shot shot = shotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shot not found"));
        Scene scene = shot.getScene();
        projectService.getProjectById(scene.getProject().getId()); // Validates ownership
        shotRepository.delete(shot);
    }
}
