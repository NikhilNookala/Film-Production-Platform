package com.filmproduction.repository;

import com.filmproduction.entity.Scene;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SceneRepository extends JpaRepository<Scene, Long> {

    List<Scene> findByProjectId(Long projectId);

    List<Scene> findByProjectIdOrderBySceneNumber(Long projectId);
}
