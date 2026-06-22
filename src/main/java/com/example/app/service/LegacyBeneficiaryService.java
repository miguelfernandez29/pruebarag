package com.example.app.service;

import com.example.app.entity.LegacyBeneficiary;
import com.example.app.repository.LegacyBeneficiaryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LegacyBeneficiaryService {

    private final LegacyBeneficiaryRepository legacyBeneficiaryRepository;

    public LegacyBeneficiaryService(LegacyBeneficiaryRepository legacyBeneficiaryRepository) {
        this.legacyBeneficiaryRepository = legacyBeneficiaryRepository;
    }

    public List<LegacyBeneficiary> findAll() {
        return legacyBeneficiaryRepository.findAll();
    }

    public Optional<LegacyBeneficiary> findById(Long id) {
        return legacyBeneficiaryRepository.findById(id);
    }

    public List<LegacyBeneficiary> findByAsset(String presentationYear, String taxType,
                                                String presentationCode, String assetSequence) {
        return legacyBeneficiaryRepository.findByPresentationYearAndTaxTypeAndPresentationCodeAndAssetSequence(
                presentationYear, taxType, presentationCode, assetSequence);
    }

    public LegacyBeneficiary create(LegacyBeneficiary beneficiary) {
        validateBeneficiaryNif(beneficiary.getBeneficiaryNif());
        validateLegacyPercentage(beneficiary);
        return legacyBeneficiaryRepository.save(beneficiary);
    }

    public LegacyBeneficiary update(Long id, LegacyBeneficiary beneficiary) {
        LegacyBeneficiary existing = legacyBeneficiaryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Legacy beneficiary not found with id: " + id));

        validateBeneficiaryNif(beneficiary.getBeneficiaryNif());
        validateLegacyPercentageForUpdate(beneficiary, existing);

        existing.setBeneficiaryNif(beneficiary.getBeneficiaryNif());
        existing.setBeneficiarySubcode(beneficiary.getBeneficiarySubcode());
        existing.setBeneficiaryName(beneficiary.getBeneficiaryName());
        existing.setLegacyPercentage(beneficiary.getLegacyPercentage());
        existing.setAcquisitionType(beneficiary.getAcquisitionType());
        existing.setLegacyIndicator(beneficiary.getLegacyIndicator());

        return legacyBeneficiaryRepository.save(existing);
    }

    public void delete(Long id) {
        if (!legacyBeneficiaryRepository.existsById(id)) {
            throw new IllegalArgumentException("Legacy beneficiary not found with id: " + id);
        }
        legacyBeneficiaryRepository.deleteById(id);
    }

    public void deleteByAsset(String presentationYear, String taxType,
                               String presentationCode, String assetSequence) {
        legacyBeneficiaryRepository.deleteByPresentationYearAndTaxTypeAndPresentationCodeAndAssetSequence(
                presentationYear, taxType, presentationCode, assetSequence);
    }

    private void validateBeneficiaryNif(String nif) {
        if (nif == null || nif.isEmpty()) {
            throw new IllegalArgumentException("Beneficiary NIF is required.");
        }
    }

    private void validateLegacyPercentage(LegacyBeneficiary beneficiary) {
        if (beneficiary.getLegacyPercentage() == null) {
            throw new IllegalArgumentException("Legacy percentage is required.");
        }
        if (beneficiary.getLegacyPercentage().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Legacy percentage must be greater than 0.");
        }
        if (beneficiary.getLegacyPercentage().compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Legacy percentage cannot exceed 100.");
        }

        BigDecimal currentTotal = legacyBeneficiaryRepository.sumLegacyPercentageByAsset(
                beneficiary.getPresentationYear(), beneficiary.getTaxType(),
                beneficiary.getPresentationCode(), beneficiary.getAssetSequence());

        BigDecimal newTotal = currentTotal.add(beneficiary.getLegacyPercentage());
        if (newTotal.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Total legacy percentage cannot exceed 100% for this asset.");
        }
    }

    private void validateLegacyPercentageForUpdate(LegacyBeneficiary newData, LegacyBeneficiary existing) {
        if (newData.getLegacyPercentage() == null) {
            throw new IllegalArgumentException("Legacy percentage is required.");
        }
        if (newData.getLegacyPercentage().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Legacy percentage must be greater than 0.");
        }
        if (newData.getLegacyPercentage().compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Legacy percentage cannot exceed 100.");
        }

        BigDecimal currentTotal = legacyBeneficiaryRepository.sumLegacyPercentageByAsset(
                existing.getPresentationYear(), existing.getTaxType(),
                existing.getPresentationCode(), existing.getAssetSequence());

        BigDecimal totalWithoutCurrent = currentTotal.subtract(
                existing.getLegacyPercentage() != null ? existing.getLegacyPercentage() : BigDecimal.ZERO);
        BigDecimal newTotal = totalWithoutCurrent.add(newData.getLegacyPercentage());

        if (newTotal.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Total legacy percentage cannot exceed 100% for this asset.");
        }
    }
}