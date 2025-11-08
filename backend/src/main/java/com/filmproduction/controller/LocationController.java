package com.filmproduction.controller;

import com.filmproduction.entity.Location;
import com.filmproduction.service.LocationService;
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
public class LocationController {

    private final LocationService locationService;

    @GetMapping("/projects/{projectId}/locations")
    public ResponseEntity<List<Location>> getLocationsByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(locationService.getLocationsByProject(projectId));
    }

    @PostMapping("/projects/{projectId}/locations")
    public ResponseEntity<Location> createLocation(@PathVariable Long projectId,
                                                    @Valid @RequestBody Location location) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(locationService.createLocation(projectId, location));
    }

    @PutMapping("/locations/{id}")
    public ResponseEntity<Location> updateLocation(@PathVariable Long id,
                                                    @Valid @RequestBody Location location) {
        return ResponseEntity.ok(locationService.updateLocation(id, location));
    }

    @DeleteMapping("/locations/{id}")
    public ResponseEntity<Void> deleteLocation(@PathVariable Long id) {
        locationService.deleteLocation(id);
        return ResponseEntity.noContent().build();
    }
}
