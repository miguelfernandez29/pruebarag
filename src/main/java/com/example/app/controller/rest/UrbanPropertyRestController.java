package com.example.app.controller.rest;

import com.example.app.dto.UrbanPropertyDTO;
import com.example.app.service.UrbanPropertyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/urban-properties")
@Tag(name = "Urban Properties", description = "Urban property management API")
public class UrbanPropertyRestController {

    private final UrbanPropertyService urbanPropertyService;

    public UrbanPropertyRestController(UrbanPropertyService urbanPropertyService) {
        this.urbanPropertyService = urbanPropertyService;
    }

    @GetMapping
    @Operation(summary = "Get all urban properties")
    public ResponseEntity<List<UrbanPropertyDTO>> getAll() {
        return ResponseEntity.ok(urbanPropertyService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get urban property by ID")
    public ResponseEntity<UrbanPropertyDTO> getById(@PathVariable Long id) {
        return urbanPropertyService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create urban property")
    public ResponseEntity<UrbanPropertyDTO> create(@Valid @RequestBody UrbanPropertyDTO dto) {
        UrbanPropertyDTO created = urbanPropertyService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update urban property")
    public ResponseEntity<UrbanPropertyDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody UrbanPropertyDTO dto) {
        UrbanPropertyDTO updated = urbanPropertyService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete urban property")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        urbanPropertyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}