package com.filmproduction.controller;

import com.filmproduction.entity.Equipment;
import com.filmproduction.service.EquipmentService;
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
public class EquipmentController {

    private final EquipmentService equipmentService;

    @GetMapping("/projects/{projectId}/equipment")
    public ResponseEntity<List<Equipment>> getEquipmentByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(equipmentService.getEquipmentByProject(projectId));
    }

    @PostMapping("/projects/{projectId}/equipment")
    public ResponseEntity<Equipment> createEquipment(@PathVariable Long projectId,
                                                      @Valid @RequestBody Equipment equipment) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(equipmentService.createEquipment(projectId, equipment));
    }

    @PutMapping("/equipment/{id}")
    public ResponseEntity<Equipment> updateEquipment(@PathVariable Long id,
                                                      @Valid @RequestBody Equipment equipment) {
        return ResponseEntity.ok(equipmentService.updateEquipment(id, equipment));
    }

    @DeleteMapping("/equipment/{id}")
    public ResponseEntity<Void> deleteEquipment(@PathVariable Long id) {
        equipmentService.deleteEquipment(id);
        return ResponseEntity.noContent().build();
    }
}
