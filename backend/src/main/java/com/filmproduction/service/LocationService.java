package com.filmproduction.service;

import com.filmproduction.entity.Location;
import com.filmproduction.entity.Project;
import com.filmproduction.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationRepository locationRepository;
    private final ProjectService projectService;

    public List<Location> getLocationsByProject(Long projectId) {
        projectService.getProjectById(projectId); // Validates ownership
        return locationRepository.findByProjectId(projectId);
    }

    @Transactional
    public Location createLocation(Long projectId, Location location) {
        Project project = projectService.getProjectById(projectId);
        location.setProject(project);
        return locationRepository.save(location);
    }

    @Transactional
    public Location updateLocation(Long id, Location locationDetails) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Location not found"));
        projectService.getProjectById(location.getProject().getId()); // Validates ownership

        location.setName(locationDetails.getName());
        location.setAddress(locationDetails.getAddress());
        location.setPhotos(locationDetails.getPhotos());
        location.setNotes(locationDetails.getNotes());
        location.setAvailability(locationDetails.getAvailability());
        return locationRepository.save(location);
    }

    @Transactional
    public void deleteLocation(Long id) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Location not found"));
        projectService.getProjectById(location.getProject().getId()); // Validates ownership
        locationRepository.delete(location);
    }
}
