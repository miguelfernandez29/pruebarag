package com.example.app.service;

import com.example.app.dto.AssetDocumentDTO;
import com.example.app.entity.AssetDocument;
import com.example.app.repository.AssetDocumentRepository;
import com.example.app.repository.GenericDataRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class AssetDocumentService {

    private final AssetDocumentRepository assetDocumentRepository;
    private final GenericDataRepository genericDataRepository;

    public AssetDocumentService(AssetDocumentRepository assetDocumentRepository,
                                GenericDataRepository genericDataRepository) {
        this.assetDocumentRepository = assetDocumentRepository;
        this.genericDataRepository = genericDataRepository;
    }

    public List<AssetDocumentDTO> findAllAssets() {
        return assetDocumentRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<AssetDocumentDTO> findAssetsByDeclaration(String presentationYear, String taxType, String presentationCode) {
        return assetDocumentRepository.findByPresentationYearAndTaxTypeAndPresentationCode(
                presentationYear, taxType, presentationCode).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<AssetDocumentDTO> findById(Long id) {
        return assetDocumentRepository.findById(id).map(this::convertToDTO);
    }

    public Optional<AssetDocumentDTO> findByKey(String presentationYear, String taxType,
                                                 String presentationCode, String assetSequence) {
        return assetDocumentRepository.findByPresentationYearAndTaxTypeAndPresentationCodeAndAssetSequence(
                presentationYear, taxType, presentationCode, assetSequence).map(this::convertToDTO);
    }

    public String generateNextAssetSequence(String presentationYear, String taxType, String presentationCode) {
        Integer maxSequence = assetDocumentRepository.findMaxAssetSequence(presentationYear, taxType, presentationCode);
        int nextSequence = (maxSequence != null ? maxSequence : 0) + 1;
        return String.format("%03d", nextSequence);
    }

    public AssetDocumentDTO createAsset(AssetDocumentDTO dto) {
        validateAssetNature(dto.getAssetNature());
        validatePositionType(dto.getPositionType());
        validateTransmissionPercentage(dto.getTransmissionPercentage());

        if (dto.getAssetSequence() == null || dto.getAssetSequence().isEmpty()) {
            dto.setAssetSequence(generateNextAssetSequence(
                    dto.getPresentationYear(), dto.getTaxType(), dto.getPresentationCode()));
        } else {
            dto.setAssetSequence(String.format("%03d", Integer.parseInt(dto.getAssetSequence())));
            Long count = assetDocumentRepository.countByKey(
                    dto.getPresentationYear(), dto.getTaxType(), dto.getPresentationCode(), dto.getAssetSequence());
            if (count > 0) {
                throw new IllegalArgumentException("Asset with this sequence already exists. Use modify instead.");
            }
        }

        AssetDocument entity = convertToEntity(dto);
        entity = assetDocumentRepository.save(entity);
        return convertToDTO(entity);
    }

    public AssetDocumentDTO updateAsset(Long id, AssetDocumentDTO dto) {
        AssetDocument existing = assetDocumentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Asset not found with id: " + id));

        if (existing.getVerificationDate() != null && existing.getVerificationId() != null) {
            throw new IllegalStateException("Cannot modify a valued asset. Access through Valued Assets Treatment.");
        }

        validateAssetNature(dto.getAssetNature());
        validatePositionType(dto.getPositionType());
        validateTransmissionPercentage(dto.getTransmissionPercentage());

        updateEntityFromDTO(existing, dto);
        existing = assetDocumentRepository.save(existing);
        return convertToDTO(existing);
    }

    public void deleteAsset(Long id) {
        AssetDocument existing = assetDocumentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Asset not found with id: " + id));

        if (existing.getBusinessAssetSequence() != null) {
            throw new IllegalStateException("Cannot delete an affected asset from the main screen.");
        }

        assetDocumentRepository.deleteById(id);
    }

    public AssetDocumentDTO markAsConformed(Long id) {
        AssetDocument asset = assetDocumentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Asset not found with id: " + id));

        if (asset.getDeclaredValue() == null || asset.getDeclaredValue().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalStateException("Declared value must be positive to mark as conformed.");
        }

        if (asset.getVerificationDate() != null) {
            throw new IllegalStateException("Valued asset must be accessed through Valued Assets Treatment.");
        }

        asset.setSituationCode("VC");
        asset.setVerifiedValue(asset.getDeclaredValue());
        asset.setConformityIndicator("S");

        asset = assetDocumentRepository.save(asset);
        return convertToDTO(asset);
    }

    public AssetDocumentDTO unmarkConformed(Long id) {
        AssetDocument asset = assetDocumentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Asset not found with id: " + id));

        String previousSituation = asset.getSituationCode();
        if ("VC".equals(previousSituation)) {
            asset.setSituationCode(null);
            asset.setConformityIndicator("N");
        }

        asset = assetDocumentRepository.save(asset);
        return convertToDTO(asset);
    }

    public boolean calculateConformity(String assetNature, String hasReferenceValue,
                                        String referenceValueValid, BigDecimal referenceValue) {
        if ("U".equals(assetNature)) {
            return "S".equals(hasReferenceValue) && "S".equals(referenceValueValid) &&
                   referenceValue != null && referenceValue.compareTo(BigDecimal.ZERO) > 0;
        } else if ("R".equals(assetNature)) {
            return "S".equals(hasReferenceValue) && "S".equals(referenceValueValid) &&
                   referenceValue != null && referenceValue.compareTo(BigDecimal.ZERO) > 0;
        }
        return false;
    }

    public BigDecimal calculateTransmissionValue(BigDecimal verifiedValue, BigDecimal transmissionPercentage) {
        if (verifiedValue == null || transmissionPercentage == null) {
            return BigDecimal.ZERO;
        }
        return verifiedValue.multiply(transmissionPercentage)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    private void validateAssetNature(String assetNature) {
        if (assetNature == null || assetNature.isEmpty()) {
            throw new IllegalArgumentException("Asset nature is required.");
        }
        genericDataRepository.findByDataTypeAndDataCode("110", assetNature)
                .orElseThrow(() -> new IllegalArgumentException("Invalid asset nature code: " + assetNature));
    }

    private void validatePositionType(String positionType) {
        if (positionType != null && !positionType.isEmpty()) {
            genericDataRepository.findByDataTypeAndDataCode("104", positionType)
                    .orElseThrow(() -> new IllegalArgumentException("Position type must be P or G."));
        }
    }

    private void validateTransmissionPercentage(BigDecimal percentage) {
        if (percentage != null) {
            if (percentage.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Transmission percentage must be greater than 0%.");
            }
            if (percentage.compareTo(new BigDecimal("100")) > 0) {
                throw new IllegalArgumentException("Transmission percentage cannot exceed 100%.");
            }
        }
    }

    private AssetDocumentDTO convertToDTO(AssetDocument entity) {
        AssetDocumentDTO dto = new AssetDocumentDTO();
        dto.setId(entity.getId());
        dto.setPresentationYear(entity.getPresentationYear());
        dto.setTaxType(entity.getTaxType());
        dto.setPresentationCode(entity.getPresentationCode());
        dto.setAssetSequence(entity.getAssetSequence());
        dto.setAssetNature(entity.getAssetNature());
        dto.setPositionType(entity.getPositionType());
        dto.setTransmissionPercentage(entity.getTransmissionPercentage());
        dto.setDeclaredValue(entity.getDeclaredValue());
        dto.setVerifiedValue(entity.getVerifiedValue());
        dto.setSituationCode(entity.getSituationCode());
        dto.setBusinessAssetSequence(entity.getBusinessAssetSequence());
        dto.setVerificationId(entity.getVerificationId());
        dto.setConformityIndicator(entity.getConformityIndicator());
        dto.setVerificationDate(entity.getVerificationDate());
        dto.setValuationNumber(entity.getValuationNumber());
        dto.setReferenceValue(entity.getReferenceValue());
        dto.setHasReferenceValue(entity.getHasReferenceValue());
        dto.setReferenceValueValid(entity.getReferenceValueValid());
        dto.setReferenceValueSituation(entity.getReferenceValueSituation());
        dto.setCausantNif(entity.getCausantNif());
        dto.setCausantSubcode(entity.getCausantSubcode());

        genericDataRepository.findByDataTypeAndDataCode("110", entity.getAssetNature())
                .ifPresent(gd -> dto.setAssetNatureDescription(gd.getAbbreviation()));

        if (entity.getPositionType() != null) {
            genericDataRepository.findByDataTypeAndDataCode("104", entity.getPositionType())
                    .ifPresent(gd -> dto.setPositionTypeDescription(gd.getAbbreviation()));
        }

        if (entity.getVerifiedValue() != null && entity.getTransmissionPercentage() != null) {
            dto.setTransmissionValue(calculateTransmissionValue(
                    entity.getVerifiedValue(), entity.getTransmissionPercentage()));
        }

        return dto;
    }

    private AssetDocument convertToEntity(AssetDocumentDTO dto) {
        AssetDocument entity = new AssetDocument();
        updateEntityFromDTO(entity, dto);
        return entity;
    }

    private void updateEntityFromDTO(AssetDocument entity, AssetDocumentDTO dto) {
        entity.setPresentationYear(dto.getPresentationYear());
        entity.setTaxType(dto.getTaxType());
        entity.setPresentationCode(dto.getPresentationCode());
        entity.setAssetSequence(dto.getAssetSequence());
        entity.setAssetNature(dto.getAssetNature());
        entity.setPositionType(dto.getPositionType());
        entity.setTransmissionPercentage(dto.getTransmissionPercentage() != null ?
                dto.getTransmissionPercentage() : new BigDecimal("100"));
        entity.setDeclaredValue(dto.getDeclaredValue());
        entity.setVerifiedValue(dto.getVerifiedValue());
        entity.setSituationCode(dto.getSituationCode());
        entity.setBusinessAssetSequence(dto.getBusinessAssetSequence());
        entity.setVerificationId(dto.getVerificationId());
        entity.setConformityIndicator(dto.getConformityIndicator());
        entity.setVerificationDate(dto.getVerificationDate());
        entity.setValuationNumber(dto.getValuationNumber());
        entity.setReferenceValue(dto.getReferenceValue());
        entity.setHasReferenceValue(dto.getHasReferenceValue());
        entity.setReferenceValueValid(dto.getReferenceValueValid());
        entity.setReferenceValueSituation(dto.getReferenceValueSituation());
        entity.setCausantNif(dto.getCausantNif());
        entity.setCausantSubcode(dto.getCausantSubcode());
    }
}