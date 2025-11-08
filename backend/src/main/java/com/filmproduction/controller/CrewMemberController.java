package com.filmproduction.controller;

import com.filmproduction.entity.CrewMember;
import com.filmproduction.service.CrewMemberService;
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
public class CrewMemberController {

    private final CrewMemberService crewMemberService;

    @GetMapping("/projects/{projectId}/crew")
    public ResponseEntity<List<CrewMember>> getCrewByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(crewMemberService.getCrewByProject(projectId));
    }

    @PostMapping("/projects/{projectId}/crew")
    public ResponseEntity<CrewMember> createCrewMember(@PathVariable Long projectId,
                                                        @Valid @RequestBody CrewMember crewMember) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(crewMemberService.createCrewMember(projectId, crewMember));
    }

    @PutMapping("/crew/{id}")
    public ResponseEntity<CrewMember> updateCrewMember(@PathVariable Long id,
                                                        @Valid @RequestBody CrewMember crewMember) {
        return ResponseEntity.ok(crewMemberService.updateCrewMember(id, crewMember));
    }

    @DeleteMapping("/crew/{id}")
    public ResponseEntity<Void> deleteCrewMember(@PathVariable Long id) {
        crewMemberService.deleteCrewMember(id);
        return ResponseEntity.noContent().build();
    }
}
