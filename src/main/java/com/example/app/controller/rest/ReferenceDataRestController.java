package com.example.app.controller.rest;

import com.example.app.entity.*;
import com.example.app.service.ReferenceDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reference-data")
@Tag(name = "Reference Data", description = "Reference data API")
public class ReferenceDataRestController {

    private final ReferenceDataService referenceDataService;

    public ReferenceDataRestController(ReferenceDataService referenceDataService) {
        this.referenceDataService = referenceDataService;
    }

    @GetMapping("/provinces")
    @Operation(summary = "Get all provinces")
    public ResponseEntity<List<Province>> getProvinces() {
        return ResponseEntity.ok(referenceDataService.getAllProvinces());
    }

    @GetMapping("/municipalities/{provinceCode}")
    @Operation(summary = "Get municipalities by province")
    public ResponseEntity<List<Municipality>> getMunicipalities(@PathVariable String provinceCode) {
        return ResponseEntity.ok(referenceDataService.getMunicipalitiesByProvince(provinceCode));
    }

    @GetMapping("/asset-natures")
    @Operation(summary = "Get asset nature types")
    public ResponseEntity<List<GenericData>> getAssetNatures() {
        return ResponseEntity.ok(referenceDataService.getAssetNatures());
    }

    @GetMapping("/position-types")
    @Operation(summary = "Get position types")
    public ResponseEntity<List<GenericData>> getPositionTypes() {
        return ResponseEntity.ok(referenceDataService.getPositionTypes());
    }

    @GetMapping("/urban-property-types")
    @Operation(summary = "Get urban property types")
    public ResponseEntity<List<PropertyType>> getUrbanPropertyTypes() {
        return ResponseEntity.ok(referenceDataService.getUrbanPropertyTypes());
    }

    @GetMapping("/rural-property-types")
    @Operation(summary = "Get rural property types")
    public ResponseEntity<List<PropertyType>> getRuralPropertyTypes() {
        return ResponseEntity.ok(referenceDataService.getRuralPropertyTypes());
    }
}