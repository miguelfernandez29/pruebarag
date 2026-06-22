package com.example.app.controller.rest;

import com.example.app.dto.RuralPropertyDTO;
import com.example.app.service.RuralPropertyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/rural-properties")
@Tag(name = "Rural Properties", description = "Rural property management API")
public class RuralPropertyRestController {

    private final RuralPropertyService ruralPropertyService;

    public RuralPropertyRestController(RuralPropertyService ruralPropertyService) {
        this.ruralPropertyService = ruralPropertyService;
    }

    @GetMapping
    @Operation(summary = "Get all rural properties")
    public ResponseEntity<List<RuralPropertyDTO>> getAll() {
        return ResponseEntity.ok(ruralPropertyService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get rural property by ID")
    public ResponseEntity<RuralPropertyDTO> getById(@PathVariable Long id) {
        return ruralPropertyService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create rural property")
    public ResponseEntity<RuralPropertyDTO> create(@Valid @RequestBody RuralPropertyDTO dto) {
        RuralPropertyDTO created = ruralPropertyService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update rural property")
    public ResponseEntity<RuralPropertyDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody RuralPropertyDTO dto) {
        RuralPropertyDTO updated = ruralPropertyService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete rural property")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ruralPropertyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}