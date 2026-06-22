package com.example.app.service;

import com.example.app.dto.UrbanPropertyDTO;
import com.example.app.entity.UrbanProperty;
import com.example.app.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class UrbanPropertyService {

    private final UrbanPropertyRepository urbanPropertyRepository;
    private final ProvinceRepository provinceRepository;
    private final MunicipalityRepository municipalityRepository;
    private final PropertyTypeRepository propertyTypeRepository;

    public UrbanPropertyService(UrbanPropertyRepository urbanPropertyRepository,
                                ProvinceRepository provinceRepository,
                                MunicipalityRepository municipalityRepository,
                                PropertyTypeRepository propertyTypeRepository) {
        this.urbanPropertyRepository = urbanPropertyRepository;
        this.provinceRepository = provinceRepository;
        this.municipalityRepository = municipalityRepository;
        this.propertyTypeRepository = propertyTypeRepository;
    }

    public List<UrbanPropertyDTO> findAll() {
        return urbanPropertyRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<UrbanPropertyDTO> findById(Long id) {
        return urbanPropertyRepository.findById(id).map(this::convertToDTO);
    }

    public Optional<UrbanPropertyDTO> findByKey(String presentationYear, String taxType,
                                                 String presentationCode, String assetSequence) {
        return urbanPropertyRepository.findByPresentationYearAndTaxTypeAndPresentationCodeAndAssetSequence(
                presentationYear, taxType, presentationCode, assetSequence).map(this::convertToDTO);
    }

    public UrbanPropertyDTO create(UrbanPropertyDTO dto) {
        validateProvinceCode(dto.getProvinceCode());
        validateMunicipalityCode(dto.getProvinceCode(), dto.getMunicipalityCode());
        validateCadastralReference(dto.getCadastralReference());
        validatePropertyType(dto.getPropertyType());
        validateConstructionYear(dto.getConstructionYear());
        validateRentalIndicator(dto.getRentalIndicator());
        validateOfficialProtection(dto.getOfficialProtectionIndicator(), dto.getDisqualificationIndicator());
        validateDeclaredValue(dto.getDeclaredValue());
        validateHabitualResidence(dto);
        validateUnits(dto.getPropertyType(), dto.getUnits());
        validateDuplicateIndicator(dto.getDuplicateIndicator());

        if (dto.getCountryCode() == null || dto.getCountryCode().isEmpty()) {
            dto.setCountryCode("ESP");
        }

        UrbanProperty entity = convertToEntity(dto);
        entity = urbanPropertyRepository.save(entity);
        return convertToDTO(entity);
    }

    public UrbanPropertyDTO update(Long id, UrbanPropertyDTO dto) {
        UrbanProperty existing = urbanPropertyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Urban property not found with id: " + id));

        validateProvinceCode(dto.getProvinceCode());
        validateMunicipalityCode(dto.getProvinceCode(), dto.getMunicipalityCode());
        validateCadastralReference(dto.getCadastralReference());
        validatePropertyType(dto.getPropertyType());
        validateConstructionYear(dto.getConstructionYear());
        validateRentalIndicator(dto.getRentalIndicator());
        validateOfficialProtection(dto.getOfficialProtectionIndicator(), dto.getDisqualificationIndicator());
        validateDeclaredValue(dto.getDeclaredValue());
        validateHabitualResidence(dto);
        validateUnits(dto.getPropertyType(), dto.getUnits());

        updateEntityFromDTO(existing, dto);
        existing = urbanPropertyRepository.save(existing);
        return convertToDTO(existing);
    }

    public void delete(Long id) {
        if (!urbanPropertyRepository.existsById(id)) {
            throw new IllegalArgumentException("Urban property not found with id: " + id);
        }
        urbanPropertyRepository.deleteById(id);
    }

    public BigDecimal calculateVerifiedValue(UrbanPropertyDTO dto) {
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
                "110", "U", paddedType, "N", "BI")
                .orElseThrow(() -> new IllegalArgumentException("Invalid property type: " + propertyType));
    }

    private void validateConstructionYear(Integer constructionYear) {
        if (constructionYear != null) {
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            if (constructionYear < 1500 || constructionYear > currentYear) {
                throw new IllegalArgumentException("Construction year must be between 1500 and current year.");
            }
        }
    }

    private void validateRentalIndicator(String rentalIndicator) {
        if (rentalIndicator != null && !rentalIndicator.isEmpty()) {
            if (!"S".equals(rentalIndicator) && !"N".equals(rentalIndicator)) {
                throw new IllegalArgumentException("Rental indicator must be S or N.");
            }
        }
    }

    private void validateOfficialProtection(String officialProtection, String disqualification) {
        if (officialProtection != null && !officialProtection.isEmpty()) {
            if (!"S".equals(officialProtection) && !"N".equals(officialProtection)) {
                throw new IllegalArgumentException("Official protection indicator must be S or N.");
            }
        }
        if (disqualification != null && !disqualification.isEmpty()) {
            if (!"S".equals(disqualification) && !"N".equals(disqualification)) {
                throw new IllegalArgumentException("Disqualification indicator must be S or N.");
            }
        }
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

    private void validateHabitualResidence(UrbanPropertyDTO dto) {
        if ("S".equals(dto.getHabitualResidenceIndicator())) {
            Long count = urbanPropertyRepository.countOtherHabitualResidences(
                    dto.getPresentationYear(), dto.getTaxType(), dto.getPresentationCode(),
                    dto.getAssetSequence() != null ? dto.getAssetSequence() : "");
            if (count > 0) {
                throw new IllegalArgumentException("Another urban property is already marked as habitual residence.");
            }
        }
    }

    private void validateUnits(String propertyType, Integer units) {
        if (units != null) {
            if ("PG".equals(propertyType)) {
                return;
            }
            if (units != 1) {
                throw new IllegalArgumentException("Only value 1 is allowed for this property type.");
            }
        }
    }

    private void validateDuplicateIndicator(String duplicateIndicator) {
        if (duplicateIndicator != null && !duplicateIndicator.isEmpty()) {
            if (!"D".equals(duplicateIndicator) && !"T".equals(duplicateIndicator)) {
                throw new IllegalArgumentException("Duplicate indicator must be D or T.");
            }
        }
    }

    private UrbanPropertyDTO convertToDTO(UrbanProperty entity) {
        UrbanPropertyDTO dto = new UrbanPropertyDTO();
        dto.setId(entity.getId());
        dto.setPresentationYear(entity.getPresentationYear());
        dto.setTaxType(entity.getTaxType());
        dto.setPresentationCode(entity.getPresentationCode());
        dto.setAssetSequence(entity.getAssetSequence());
        dto.setProvinceCode(entity.getProvinceCode());
        dto.setMunicipalityCode(entity.getMunicipalityCode());
        dto.setStreetTypeCode(entity.getStreetTypeCode());
        dto.setStreetName(entity.getStreetName());
        dto.setStreetNumber(entity.getStreetNumber());
        dto.setPostalCode(entity.getPostalCode());
        dto.setCountryCode(entity.getCountryCode());
        dto.setCadastralReference(entity.getCadastralReference());
        dto.setPropertyType(entity.getPropertyType());
        dto.setPositionType(entity.getPositionType());
        dto.setTransmissionPercentage(entity.getTransmissionPercentage());
        dto.setUnits(entity.getUnits());
        dto.setSurfaceArea(entity.getSurfaceArea());
        dto.setConstructionYear(entity.getConstructionYear());
        dto.setSituationCode(entity.getSituationCode());
        dto.setRentalIndicator(entity.getRentalIndicator());
        dto.setRentalContractYear(entity.getRentalContractYear());
        dto.setOfficialProtectionIndicator(entity.getOfficialProtectionIndicator());
        dto.setDisqualificationIndicator(entity.getDisqualificationIndicator());
        dto.setMaxSalePrice(entity.getMaxSalePrice());
        dto.setDeclaredValue(entity.getDeclaredValue());
        dto.setVerifiedValue(entity.getVerifiedValue());
        dto.setHabitualResidenceIndicator(entity.getHabitualResidenceIndicator());
        dto.setHabitualResidenceValue(entity.getHabitualResidenceValue());
        dto.setUrbanZoneCode(entity.getUrbanZoneCode());
        dto.setDuplicateIndicator(entity.getDuplicateIndicator());
        dto.setStairway(entity.getStairway());
        dto.setFloor(entity.getFloor());
        dto.setDoor(entity.getDoor());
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
                    "110", "U", entity.getPropertyType(), "N", "BI")
                    .ifPresent(pt -> dto.setPropertyTypeDescription(pt.getDescription()));
        }

        if (entity.getVerifiedValue() != null && entity.getTransmissionPercentage() != null) {
            dto.setTransmissionValue(calculateTransmissionValue(
                    entity.getVerifiedValue(), entity.getTransmissionPercentage()));
        }

        return dto;
    }

    private UrbanProperty convertToEntity(UrbanPropertyDTO dto) {
        UrbanProperty entity = new UrbanProperty();
        updateEntityFromDTO(entity, dto);
        return entity;
    }

    private void updateEntityFromDTO(UrbanProperty entity, UrbanPropertyDTO dto) {
        entity.setPresentationYear(dto.getPresentationYear());
        entity.setTaxType(dto.getTaxType());
        entity.setPresentationCode(dto.getPresentationCode());
        entity.setAssetSequence(dto.getAssetSequence());
        entity.setProvinceCode(String.format("%02d", Integer.parseInt(dto.getProvinceCode())));
        entity.setMunicipalityCode(String.format("%03d", Integer.parseInt(dto.getMunicipalityCode())));
        entity.setStreetTypeCode(dto.getStreetTypeCode());
        entity.setStreetName(dto.getStreetName());
        entity.setStreetNumber(dto.getStreetNumber());
        entity.setPostalCode(dto.getPostalCode());
        entity.setCountryCode(dto.getCountryCode() != null ? dto.getCountryCode() : "ESP");
        entity.setCadastralReference(dto.getCadastralReference() != null ?
                dto.getCadastralReference().replaceAll("\\s+", "") : null);
        entity.setPropertyType(String.format("%02s", dto.getPropertyType()).replace(' ', '0'));
        entity.setPositionType(dto.getPositionType());
        entity.setTransmissionPercentage(dto.getTransmissionPercentage() != null ?
                dto.getTransmissionPercentage() : new BigDecimal("100"));
        entity.setUnits(dto.getUnits() != null ? dto.getUnits() : 1);
        entity.setSurfaceArea(dto.getSurfaceArea());
        entity.setConstructionYear(dto.getConstructionYear());
        entity.setSituationCode(dto.getSituationCode());
        entity.setRentalIndicator(dto.getRentalIndicator());
        entity.setRentalContractYear(dto.getRentalContractYear());
        entity.setOfficialProtectionIndicator(dto.getOfficialProtectionIndicator());
        entity.setDisqualificationIndicator(dto.getDisqualificationIndicator());
        entity.setMaxSalePrice(dto.getMaxSalePrice());
        entity.setDeclaredValue(dto.getDeclaredValue());
        entity.setVerifiedValue(dto.getVerifiedValue());
        entity.setHabitualResidenceIndicator(dto.getHabitualResidenceIndicator());
        entity.setHabitualResidenceValue(dto.getHabitualResidenceValue());
        entity.setUrbanZoneCode(dto.getUrbanZoneCode());
        entity.setDuplicateIndicator(dto.getDuplicateIndicator());
        entity.setStairway(dto.getStairway());
        entity.setFloor(dto.getFloor());
        entity.setDoor(dto.getDoor());
        entity.setObservations(dto.getObservations());
        entity.setReferenceValue(dto.getReferenceValue());
        entity.setHasReferenceValue(dto.getHasReferenceValue());
        entity.setReferenceValueValid(dto.getReferenceValueValid());
    }
}