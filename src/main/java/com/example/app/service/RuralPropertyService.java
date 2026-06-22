package com.example.app.service;

import com.example.app.dto.RuralPropertyDTO;
import com.example.app.entity.RuralProperty;
import com.example.app.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class RuralPropertyService {

    private final RuralPropertyRepository ruralPropertyRepository;
    private final ProvinceRepository provinceRepository;
    private final MunicipalityRepository municipalityRepository;
    private final PropertyTypeRepository propertyTypeRepository;

    public RuralPropertyService(RuralPropertyRepository ruralPropertyRepository,
                                ProvinceRepository provinceRepository,
                                MunicipalityRepository municipalityRepository,
                                PropertyTypeRepository propertyTypeRepository) {
        this.ruralPropertyRepository = ruralPropertyRepository;
        this.provinceRepository = provinceRepository;
        this.municipalityRepository = municipalityRepository;
        this.propertyTypeRepository = propertyTypeRepository;
    }

    public List<RuralPropertyDTO> findAll() {
        return ruralPropertyRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<RuralPropertyDTO> findById(Long id) {
        return ruralPropertyRepository.findById(id).map(this::convertToDTO);
    }

    public Optional<RuralPropertyDTO> findByKey(String presentationYear, String taxType,
                                                 String presentationCode, String assetSequence) {
        return ruralPropertyRepository.findByPresentationYearAndTaxTypeAndPresentationCodeAndAssetSequence(
                presentationYear, taxType, presentationCode, assetSequence).map(this::convertToDTO);
    }

    public RuralPropertyDTO create(RuralPropertyDTO dto) {
        validateProvinceCode(dto.getProvinceCode());
        validateMunicipalityCode(dto.getProvinceCode(), dto.getMunicipalityCode());
        validateCadastralReference(dto.getCadastralReference());
        validatePropertyType(dto.getPropertyType());
        validateDeclaredValue(dto.getDeclaredValue());

        if (dto.getCountryCode() == null || dto.getCountryCode().isEmpty()) {
            dto.setCountryCode("ESP");
        }

        RuralProperty entity = convertToEntity(dto);
        entity = ruralPropertyRepository.save(entity);
        return convertToDTO(entity);
    }

    public RuralPropertyDTO update(Long id, RuralPropertyDTO dto) {
        RuralProperty existing = ruralPropertyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rural property not found with id: " + id));

        validateProvinceCode(dto.getProvinceCode());
        validateMunicipalityCode(dto.getProvinceCode(), dto.getMunicipalityCode());
        validateCadastralReference(dto.getCadastralReference());
        validatePropertyType(dto.getPropertyType());
        validateDeclaredValue(dto.getDeclaredValue());

        updateEntityFromDTO(existing, dto);
        existing = ruralPropertyRepository.save(existing);
        return convertToDTO(existing);
    }

    public void delete(Long id) {
        if (!ruralPropertyRepository.existsById(id)) {
            throw new IllegalArgumentException("Rural property not found with id: " + id);
        }
        ruralPropertyRepository.deleteById(id);
    }

    public BigDecimal calculateVerifiedValue(RuralPropertyDTO dto) {
        if ("S".equals(dto.getHasReferenceValue()) && "S".equals(dto.getReferenceValueValid()) &&
            dto.getReferenceValue() != null && dto.getReferenceValue().compareTo(BigDecimal.ZERO) > 0) {
            return dto.getReferenceValue();
        }
        return dto.getDeclaredValue();
    }

    public BigDecimal calculateTransmissionValue(BigDecimal verifiedValue, BigDecimal transmissionPercentage) {
        if (verifiedValue == null || transmissionPercentage == null) {
            return BigDecimal.ZERO;
        }
        return verifiedValue.multiply(transmissionPercentage)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    private void validateProvinceCode(String provinceCode) {
        if (provinceCode == null || provinceCode.isEmpty()) {
            throw new IllegalArgumentException("Province code is required.");
        }
        String paddedCode = String.format("%02d", Integer.parseInt(provinceCode));
        provinceRepository.findById(paddedCode)
                .orElseThrow(() -> new IllegalArgumentException("Invalid province code: " + provinceCode));
    }

    private void validateMunicipalityCode(String provinceCode, String municipalityCode) {
        if (municipalityCode == null || municipalityCode.isEmpty()) {
            throw new IllegalArgumentException("Municipality code is required.");
        }
        if (provinceCode == null || provinceCode.isEmpty()) {
            throw new IllegalArgumentException("Province is required to validate municipality.");
        }
        String paddedProvince = String.format("%02d", Integer.parseInt(provinceCode));
        String paddedMunicipality = String.format("%03d", Integer.parseInt(municipalityCode));
        municipalityRepository.findByProvinceCodeAndCode(paddedProvince, paddedMunicipality)
                .orElseThrow(() -> new IllegalArgumentException("Invalid municipality code for the selected province."));
    }

    private void validateCadastralReference(String cadastralReference) {
        if (cadastralReference != null && !cadastralReference.isEmpty()) {
            String cleaned = cadastralReference.replaceAll("\\s+", "");
            if (cleaned.length() != 20) {
                throw new IllegalArgumentException("Cadastral reference must be 20 characters.");
            }
        }
    }

    private void validatePropertyType(String propertyType) {
        if (propertyType == null || propertyType.isEmpty()) {
            throw new IllegalArgumentException("Property type is required.");
        }
        String paddedType = String.format("%02s", propertyType).replace(' ', '0');
        propertyTypeRepository.findByNatureType1AndNatureType2AndTypeCodeAndInactiveIndicatorAndElementType(
                "110", "R", paddedType, "N", "BI")
                .orElseThrow(() -> new IllegalArgumentException("Invalid property type: " + propertyType));
    }

    private void validateDeclaredValue(BigDecimal declaredValue) {
        if (declaredValue == null) {
            throw new IllegalArgumentException("Declared value is required.");
        }
        if (declaredValue.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Declared value must be greater than 0.");
        }
        BigDecimal maxValue = new BigDecimal("999999999999.99");
        if (declaredValue.compareTo(maxValue) > 0) {
            throw new IllegalArgumentException("Declared value exceeds maximum allowed: 999,999,999,999.99");
        }
    }

    private RuralPropertyDTO convertToDTO(RuralProperty entity) {
        RuralPropertyDTO dto = new RuralPropertyDTO();
        dto.setId(entity.getId());
        dto.setPresentationYear(entity.getPresentationYear());
        dto.setTaxType(entity.getTaxType());
        dto.setPresentationCode(entity.getPresentationCode());
        dto.setAssetSequence(entity.getAssetSequence());
        dto.setProvinceCode(entity.getProvinceCode());
        dto.setMunicipalityCode(entity.getMunicipalityCode());
        dto.setPostalCode(entity.getPostalCode());
        dto.setCountryCode(entity.getCountryCode());
        dto.setCadastralReference(entity.getCadastralReference());
        dto.setPolygon(entity.getPolygon());
        dto.setParcel(entity.getParcel());
        dto.setLocation(entity.getLocation());
        dto.setPropertyType(entity.getPropertyType());
        dto.setPositionType(entity.getPositionType());
        dto.setTransmissionPercentage(entity.getTransmissionPercentage());
        dto.setMeasurementUnitType(entity.getMeasurementUnitType());
        dto.setMeasurementUnit(entity.getMeasurementUnit());
        dto.setSurfaceArea(entity.getSurfaceArea());
        dto.setDeclaredValue(entity.getDeclaredValue());
        dto.setVerifiedValue(entity.getVerifiedValue());
        dto.setLivestockType(entity.getLivestockType());
        dto.setObservations(entity.getObservations());
        dto.setReferenceValue(entity.getReferenceValue());
        dto.setHasReferenceValue(entity.getHasReferenceValue());
        dto.setReferenceValueValid(entity.getReferenceValueValid());

        provinceRepository.findById(entity.getProvinceCode())
                .ifPresent(p -> dto.setProvinceDescription(p.getDescription()));

        if (entity.getProvinceCode() != null && entity.getMunicipalityCode() != null) {
            municipalityRepository.findByProvinceCodeAndCode(entity.getProvinceCode(), entity.getMunicipalityCode())
                    .ifPresent(m -> dto.setMunicipalityDescription(m.getDescription()));
        }

        if (entity.getPropertyType() != null) {
            propertyTypeRepository.findByNatureType1AndNatureType2AndTypeCodeAndInactiveIndicatorAndElementType(
                    "110", "R", entity.getPropertyType(), "N", "BI")
                    .ifPresent(pt -> dto.setPropertyTypeDescription(pt.getDescription()));
        }

        if (entity.getVerifiedValue() != null && entity.getTransmissionPercentage() != null) {
            dto.setTransmissionValue(calculateTransmissionValue(
                    entity.getVerifiedValue(), entity.getTransmissionPercentage()));
        }

        return dto;
    }

    private RuralProperty convertToEntity(RuralPropertyDTO dto) {
        RuralProperty entity = new RuralProperty();
        updateEntityFromDTO(entity, dto);
        return entity;
    }

    private void updateEntityFromDTO(RuralProperty entity, RuralPropertyDTO dto) {
        entity.setPresentationYear(dto.getPresentationYear());
        entity.setTaxType(dto.getTaxType());
        entity.setPresentationCode(dto.getPresentationCode());
        entity.setAssetSequence(dto.getAssetSequence());
        entity.setProvinceCode(String.format("%02d", Integer.parseInt(dto.getProvinceCode())));
        entity.setMunicipalityCode(String.format("%03d", Integer.parseInt(dto.getMunicipalityCode())));
        entity.setPostalCode(dto.getPostalCode());
        entity.setCountryCode(dto.getCountryCode() != null ? dto.getCountryCode() : "ESP");
        entity.setCadastralReference(dto.getCadastralReference() != null ?
                dto.getCadastralReference().replaceAll("\\s+", "") : null);
        entity.setPolygon(dto.getPolygon());
        entity.setParcel(dto.getParcel());
        entity.setLocation(dto.getLocation());
        entity.setPropertyType(String.format("%02s", dto.getPropertyType()).replace(' ', '0'));
        entity.setPositionType(dto.getPositionType());
        entity.setTransmissionPercentage(dto.getTransmissionPercentage() != null ?
                dto.getTransmissionPercentage() : new BigDecimal("100"));
        entity.setMeasurementUnitType(dto.getMeasurementUnitType());
        entity.setMeasurementUnit(dto.getMeasurementUnit());
        entity.setSurfaceArea(dto.getSurfaceArea());
        entity.setDeclaredValue(dto.getDeclaredValue());
        entity.setVerifiedValue(dto.getVerifiedValue());
        entity.setLivestockType(dto.getLivestockType());
        entity.setObservations(dto.getObservations());
        entity.setReferenceValue(dto.getReferenceValue());
        entity.setHasReferenceValue(dto.getHasReferenceValue());
        entity.setReferenceValueValid(dto.getReferenceValueValid());
    }
}