package com.example.app.service;

import com.example.app.dto.VehicleDTO;
import com.example.app.entity.Vehicle;
import com.example.app.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<VehicleDTO> findAll() {
        return vehicleRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<VehicleDTO> findById(Long id) {
        return vehicleRepository.findById(id).map(this::convertToDTO);
    }

    public Optional<VehicleDTO> findByKey(String presentationYear, String taxType,
                                           String presentationCode, String assetSequence) {
        return vehicleRepository.findByPresentationYearAndTaxTypeAndPresentationCodeAndAssetSequence(
                presentationYear, taxType, presentationCode, assetSequence).map(this::convertToDTO);
    }

    public VehicleDTO create(VehicleDTO dto) {
        validateRegistrationDate(dto.getRegistrationDate());
        validateVehicleType(dto.getVehicleType());
        validateBrand(dto.getBrand());
        validateDeclaredValue(dto.getDeclaredValue());

        Vehicle entity = convertToEntity(dto);
        entity = vehicleRepository.save(entity);
        return convertToDTO(entity);
    }

    public VehicleDTO update(Long id, VehicleDTO dto) {
        Vehicle existing = vehicleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found with id: " + id));

        validateRegistrationDate(dto.getRegistrationDate());
        validateVehicleType(dto.getVehicleType());
        validateBrand(dto.getBrand());
        validateDeclaredValue(dto.getDeclaredValue());

        updateEntityFromDTO(existing, dto);
        existing = vehicleRepository.save(existing);
        return convertToDTO(existing);
    }

    public void delete(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new IllegalArgumentException("Vehicle not found with id: " + id);
        }
        vehicleRepository.deleteById(id);
    }

    public BigDecimal calculateDepreciatedValue(BigDecimal catalogValue, Date registrationDate, Date accrualDate) {
        if (catalogValue == null || registrationDate == null || accrualDate == null) {
            return BigDecimal.ZERO;
        }

        Calendar regCal = Calendar.getInstance();
        regCal.setTime(registrationDate);
        int regYear = regCal.get(Calendar.YEAR);

        Calendar accCal = Calendar.getInstance();
        accCal.setTime(accrualDate);
        int accYear = accCal.get(Calendar.YEAR);

        int yearsOld = accYear - regYear;
        if (yearsOld < 0) {
            yearsOld = 0;
        }

        BigDecimal depreciationFactor;
        if (yearsOld == 0) {
            depreciationFactor = new BigDecimal("1.00");
        } else if (yearsOld == 1) {
            depreciationFactor = new BigDecimal("0.84");
        } else if (yearsOld == 2) {
            depreciationFactor = new BigDecimal("0.67");
        } else if (yearsOld == 3) {
            depreciationFactor = new BigDecimal("0.56");
        } else if (yearsOld == 4) {
            depreciationFactor = new BigDecimal("0.47");
        } else if (yearsOld == 5) {
            depreciationFactor = new BigDecimal("0.39");
        } else if (yearsOld == 6) {
            depreciationFactor = new BigDecimal("0.34");
        } else if (yearsOld == 7) {
            depreciationFactor = new BigDecimal("0.28");
        } else if (yearsOld == 8) {
            depreciationFactor = new BigDecimal("0.24");
        } else if (yearsOld == 9) {
            depreciationFactor = new BigDecimal("0.19");
        } else if (yearsOld == 10) {
            depreciationFactor = new BigDecimal("0.17");
        } else if (yearsOld == 11) {
            depreciationFactor = new BigDecimal("0.13");
        } else {
            depreciationFactor = new BigDecimal("0.10");
        }

        return catalogValue.multiply(depreciationFactor).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateTransmissionValue(BigDecimal verifiedValue, BigDecimal ownershipPercentage) {
        if (verifiedValue == null || ownershipPercentage == null) {
            return BigDecimal.ZERO;
        }
        return verifiedValue.multiply(ownershipPercentage)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    private void validateRegistrationDate(Date registrationDate) {
        if (registrationDate == null) {
            throw new IllegalArgumentException("Registration date is required.");
        }
        if (registrationDate.after(new Date())) {
            throw new IllegalArgumentException("Registration date cannot be in the future.");
        }
    }

    private void validateVehicleType(String vehicleType) {
        if (vehicleType == null || vehicleType.isEmpty()) {
            throw new IllegalArgumentException("Vehicle type is required.");
        }
    }

    private void validateBrand(String brand) {
        if (brand == null || brand.isEmpty()) {
            throw new IllegalArgumentException("Brand is required.");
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

    private VehicleDTO convertToDTO(Vehicle entity) {
        VehicleDTO dto = new VehicleDTO();
        dto.setId(entity.getId());
        dto.setPresentationYear(entity.getPresentationYear());
        dto.setTaxType(entity.getTaxType());
        dto.setPresentationCode(entity.getPresentationCode());
        dto.setAssetSequence(entity.getAssetSequence());
        dto.setRegistrationDate(entity.getRegistrationDate());
        dto.setVehicleType(entity.getVehicleType());
        dto.setBrand(entity.getBrand());
        dto.setModel(entity.getModel());
        dto.setModelDescription(entity.getModelDescription());
        dto.setEngineDisplacement(entity.getEngineDisplacement());
        dto.setPositionType(entity.getPositionType());
        dto.setOwnershipPercentage(entity.getOwnershipPercentage());
        dto.setDeclaredValue(entity.getDeclaredValue());
        dto.setVerifiedValue(entity.getVerifiedValue());
        dto.setCatalogValue(entity.getCatalogValue());
        dto.setObservations(entity.getObservations());

        if (entity.getVerifiedValue() != null && entity.getOwnershipPercentage() != null) {
            dto.setTransmissionValue(calculateTransmissionValue(
                    entity.getVerifiedValue(), entity.getOwnershipPercentage()));
        }

        return dto;
    }

    private Vehicle convertToEntity(VehicleDTO dto) {
        Vehicle entity = new Vehicle();
        updateEntityFromDTO(entity, dto);
        return entity;
    }

    private void updateEntityFromDTO(Vehicle entity, VehicleDTO dto) {
        entity.setPresentationYear(dto.getPresentationYear());
        entity.setTaxType(dto.getTaxType());
        entity.setPresentationCode(dto.getPresentationCode());
        entity.setAssetSequence(dto.getAssetSequence());
        entity.setRegistrationDate(dto.getRegistrationDate());
        entity.setVehicleType(dto.getVehicleType());
        entity.setBrand(dto.getBrand());
        entity.setModel(dto.getModel());
        entity.setModelDescription(dto.getModelDescription());
        entity.setEngineDisplacement(dto.getEngineDisplacement());
        entity.setPositionType(dto.getPositionType());
        entity.setOwnershipPercentage(dto.getOwnershipPercentage() != null ?
                dto.getOwnershipPercentage() : new BigDecimal("100"));
        entity.setDeclaredValue(dto.getDeclaredValue());
        entity.setVerifiedValue(dto.getVerifiedValue());
        entity.setCatalogValue(dto.getCatalogValue());
        entity.setObservations(dto.getObservations());
    }
}