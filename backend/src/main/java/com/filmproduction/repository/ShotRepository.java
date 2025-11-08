package com.filmproduction.repository;

import com.filmproduction.entity.Shot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShotRepository extends JpaRepository<Shot, Long> {

    List<Shot> findBySceneId(Long sceneId);

    List<Shot> findBySceneIdOrderByShotNumber(Long sceneId);
}
