package com.filmproduction.controller;

import com.filmproduction.entity.Scene;
import com.filmproduction.entity.Shot;
import com.filmproduction.service.SceneService;
import com.filmproduction.service.ShotService;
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
public class SceneController {

    private final SceneService sceneService;
    private final ShotService shotService;

    @GetMapping("/projects/{projectId}/scenes")
    public ResponseEntity<List<Scene>> getScenesByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(sceneService.getScenesByProject(projectId));
    }

    @PostMapping("/projects/{projectId}/scenes")
    public ResponseEntity<Scene> createScene(@PathVariable Long projectId,
                                              @Valid @RequestBody Scene scene) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(sceneService.createScene(projectId, scene));
    }

    @PutMapping("/scenes/{id}")
    public ResponseEntity<Scene> updateScene(@PathVariable Long id,
                                              @Valid @RequestBody Scene scene) {
        return ResponseEntity.ok(sceneService.updateScene(id, scene));
    }

    @DeleteMapping("/scenes/{id}")
    public ResponseEntity<Void> deleteScene(@PathVariable Long id) {
        sceneService.deleteScene(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/scenes/{id}/shots")
    public ResponseEntity<List<Shot>> getShotsByScene(@PathVariable Long id) {
        return ResponseEntity.ok(shotService.getShotsByScene(id));
    }

    @PostMapping("/scenes/{id}/shots")
    public ResponseEntity<Shot> createShot(@PathVariable Long id,
                                            @Valid @RequestBody Shot shot) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(shotService.createShot(id, shot));
    }
}
