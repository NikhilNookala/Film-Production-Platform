package com.filmproduction.service;

import com.filmproduction.entity.Equipment;
import com.filmproduction.entity.Project;
import com.filmproduction.repository.EquipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;
    private final ProjectService projectService;

    public List<Equipment> getEquipmentByProject(Long projectId) {
        projectService.getProjectById(projectId); // Validates ownership
        return equipmentRepository.findByProjectId(projectId);
    }

    @Transactional
    public Equipment createEquipment(Long projectId, Equipment equipment) {
        Project project = projectService.getProjectById(projectId);
        equipment.setProject(project);
        return equipmentRepository.save(equipment);
    }

    @Transactional
    public Equipment updateEquipment(Long id, Equipment equipmentDetails) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found"));
        projectService.getProjectById(equipment.getProject().getId()); // Validates ownership

        equipment.setName(equipmentDetails.getName());
        equipment.setCategory(equipmentDetails.getCategory());
        equipment.setQuantity(equipmentDetails.getQuantity());
        equipment.setStatus(equipmentDetails.getStatus());
        equipment.setNotes(equipmentDetails.getNotes());
        return equipmentRepository.save(equipment);
    }

    @Transactional
    public void deleteEquipment(Long id) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipment not found"));
        projectService.getProjectById(equipment.getProject().getId()); // Validates ownership
        equipmentRepository.delete(equipment);
    }
}
