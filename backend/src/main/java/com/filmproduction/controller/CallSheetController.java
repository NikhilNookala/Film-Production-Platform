package com.filmproduction.controller;

import com.filmproduction.entity.CallSheet;
import com.filmproduction.service.CallSheetService;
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
public class CallSheetController {

    private final CallSheetService callSheetService;

    @GetMapping("/projects/{projectId}/call-sheets")
    public ResponseEntity<List<CallSheet>> getCallSheetsByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(callSheetService.getCallSheetsByProject(projectId));
    }

    @GetMapping("/call-sheets/{id}")
    public ResponseEntity<CallSheet> getCallSheetById(@PathVariable Long id) {
        return ResponseEntity.ok(callSheetService.getCallSheetById(id));
    }

    @PostMapping("/projects/{projectId}/call-sheets")
    public ResponseEntity<CallSheet> createCallSheet(@PathVariable Long projectId,
                                                      @Valid @RequestBody CallSheet callSheet) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(callSheetService.createCallSheet(projectId, callSheet));
    }

    @PutMapping("/call-sheets/{id}")
    public ResponseEntity<CallSheet> updateCallSheet(@PathVariable Long id,
                                                      @Valid @RequestBody CallSheet callSheet) {
        return ResponseEntity.ok(callSheetService.updateCallSheet(id, callSheet));
    }

    @DeleteMapping("/call-sheets/{id}")
    public ResponseEntity<Void> deleteCallSheet(@PathVariable Long id) {
        callSheetService.deleteCallSheet(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/call-sheets/{id}/pdf")
    public ResponseEntity<String> generateCallSheetPdf(@PathVariable Long id) {
        // PDF generation can be implemented using iText or similar library
        // For now, returning a placeholder
        return ResponseEntity.ok("PDF generation endpoint - implement with iText library");
    }
}
