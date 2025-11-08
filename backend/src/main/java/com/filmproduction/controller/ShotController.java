package com.filmproduction.controller;

import com.filmproduction.entity.Shot;
import com.filmproduction.service.ShotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shots")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ShotController {

    private final ShotService shotService;

    @PutMapping("/{id}")
    public ResponseEntity<Shot> updateShot(@PathVariable Long id,
                                            @Valid @RequestBody Shot shot) {
        return ResponseEntity.ok(shotService.updateShot(id, shot));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShot(@PathVariable Long id) {
        shotService.deleteShot(id);
        return ResponseEntity.noContent().build();
    }
}
