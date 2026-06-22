package com.example.app.controller.rest;

import com.example.app.dto.AssetDocumentDTO;
import com.example.app.service.AssetDocumentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/assets")
@Tag(name = "Asset Documents", description = "Asset document management API")
public class AssetDocumentRestController {

    private final AssetDocumentService assetDocumentService;

    public AssetDocumentRestController(AssetDocumentService assetDocumentService) {
        this.assetDocumentService = assetDocumentService;
    }

    @GetMapping
    @Operation(summary = "Get all assets")
    public ResponseEntity<List<AssetDocumentDTO>> getAllAssets() {
        return ResponseEntity.ok(assetDocumentService.findAllAssets());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get asset by ID")
    public ResponseEntity<AssetDocumentDTO> getAssetById(@PathVariable Long id) {
        return assetDocumentService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/declaration/{year}/{taxType}/{code}")
    @Operation(summary = "Get assets by declaration")
    public ResponseEntity<List<AssetDocumentDTO>> getAssetsByDeclaration(
            @PathVariable String year,
            @PathVariable String taxType,
            @PathVariable String code) {
        return ResponseEntity.ok(assetDocumentService.findAssetsByDeclaration(year, taxType, code));
    }

    @GetMapping("/next-sequence/{year}/{taxType}/{code}")
    @Operation(summary = "Get next asset sequence number")
    public ResponseEntity<String> getNextSequence(
            @PathVariable String year,
            @PathVariable String taxType,
            @PathVariable String code) {
        return ResponseEntity.ok(assetDocumentService.generateNextAssetSequence(year, taxType, code));
    }

    @PostMapping
    @Operation(summary = "Create new asset")
    public ResponseEntity<AssetDocumentDTO> createAsset(@Valid @RequestBody AssetDocumentDTO dto) {
        AssetDocumentDTO created = assetDocumentService.createAsset(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update asset")
    public ResponseEntity<AssetDocumentDTO> updateAsset(
            @PathVariable Long id,
            @Valid @RequestBody AssetDocumentDTO dto) {
        AssetDocumentDTO updated = assetDocumentService.updateAsset(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete asset")
    public ResponseEntity<Void> deleteAsset(@PathVariable Long id) {
        assetDocumentService.deleteAsset(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/conform")
    @Operation(summary = "Mark asset as conformed")
    public ResponseEntity<AssetDocumentDTO> markAsConformed(@PathVariable Long id) {
        AssetDocumentDTO updated = assetDocumentService.markAsConformed(id);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/unconform")
    @Operation(summary = "Unmark asset conformity")
    public ResponseEntity<AssetDocumentDTO> unmarkConformed(@PathVariable Long id) {
        AssetDocumentDTO updated = assetDocumentService.unmarkConformed(id);
        return ResponseEntity.ok(updated);
    }
}