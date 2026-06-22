package com.example.app.dto;

import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;

public class AssetDocumentDTO {

    private Long id;

    @NotBlank(message = "Presentation year is required")
    @Size(max = 4, message = "Presentation year must be at most 4 characters")
    private String presentationYear;

    @NotBlank(message = "Tax type is required")
    @Size(max = 2, message = "Tax type must be at most 2 characters")
    private String taxType;

    @NotBlank(message = "Presentation code is required")
    @Size(max = 14, message = "Presentation code must be at most 14 characters")
    private String presentationCode;

    @Size(max = 3, message = "Asset sequence must be at most 3 characters")
    private String assetSequence;

    @NotBlank(message = "Asset nature is required")
    @Size(max = 1, message = "Asset nature must be 1 character")
    @Pattern(regexp = "[URTACVNG]", message = "Asset nature must be U, R, T, A, C, V, N, or G")
    private String assetNature;

    @Size(max = 1, message = "Position type must be 1 character")
    @Pattern(regexp = "[PG]?", message = "Position type must be P or G")
    private String positionType;

    @DecimalMin(value = "0.01", message = "Transmission percentage must be greater than 0")
    @DecimalMax(value = "100.00", message = "Transmission percentage cannot exceed 100")
    private BigDecimal transmissionPercentage;

    @DecimalMin(value = "0.00", message = "Declared value cannot be negative")
    private BigDecimal declaredValue;

    @DecimalMin(value = "0.00", message = "Verified value cannot be negative")
    private BigDecimal verifiedValue;

    @Size(max = 2, message = "Situation code must be at most 2 characters")
    private String situationCode;

    private String businessAssetSequence;
    private String verificationId;
    private String conformityIndicator;
    private Date verificationDate;
    private Long valuationNumber;
    private BigDecimal referenceValue;
    private String hasReferenceValue;
    private String referenceValueValid;
    private String referenceValueSituation;
    private String causantNif;
    private String causantSubcode;

    private String assetNatureDescription;
    private String positionTypeDescription;
    private BigDecimal transmissionValue;

    public AssetDocumentDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPresentationYear() {
        return presentationYear;
    }

    public void setPresentationYear(String presentationYear) {
        this.presentationYear = presentationYear;
    }

    public String getTaxType() {
        return taxType;
    }

    public void setTaxType(String taxType) {
        this.taxType = taxType;
    }

    public String getPresentationCode() {
        return presentationCode;
    }

    public void setPresentationCode(String presentationCode) {
        this.presentationCode = presentationCode;
    }

    public String getAssetSequence() {
        return assetSequence;
    }

    public void setAssetSequence(String assetSequence) {
        this.assetSequence = assetSequence;
    }

    public String getAssetNature() {
        return assetNature;
    }

    public void setAssetNature(String assetNature) {
        this.assetNature = assetNature;
    }

    public String getPositionType() {
        return positionType;
    }

    public void setPositionType(String positionType) {
        this.positionType = positionType;
    }

    public BigDecimal getTransmissionPercentage() {
        return transmissionPercentage;
    }

    public void setTransmissionPercentage(BigDecimal transmissionPercentage) {
        this.transmissionPercentage = transmissionPercentage;
    }

    public BigDecimal getDeclaredValue() {
        return declaredValue;
    }

    public void setDeclaredValue(BigDecimal declaredValue) {
        this.declaredValue = declaredValue;
    }

    public BigDecimal getVerifiedValue() {
        return verifiedValue;
    }

    public void setVerifiedValue(BigDecimal verifiedValue) {
        this.verifiedValue = verifiedValue;
    }

    public String getSituationCode() {
        return situationCode;
    }

    public void setSituationCode(String situationCode) {
        this.situationCode = situationCode;
    }

    public String getBusinessAssetSequence() {
        return businessAssetSequence;
    }

    public void setBusinessAssetSequence(String businessAssetSequence) {
        this.businessAssetSequence = businessAssetSequence;
    }

    public String getVerificationId() {
        return verificationId;
    }

    public void setVerificationId(String verificationId) {
        this.verificationId = verificationId;
    }

    public String getConformityIndicator() {
        return conformityIndicator;
    }

    public void setConformityIndicator(String conformityIndicator) {
        this.conformityIndicator = conformityIndicator;
    }

    public Date getVerificationDate() {
        return verificationDate;
    }

    public void setVerificationDate(Date verificationDate) {
        this.verificationDate = verificationDate;
    }

    public Long getValuationNumber() {
        return valuationNumber;
    }

    public void setValuationNumber(Long valuationNumber) {
        this.valuationNumber = valuationNumber;
    }

    public BigDecimal getReferenceValue() {
        return referenceValue;
    }

    public void setReferenceValue(BigDecimal referenceValue) {
        this.referenceValue = referenceValue;
    }

    public String getHasReferenceValue() {
        return hasReferenceValue;
    }

    public void setHasReferenceValue(String hasReferenceValue) {
        this.hasReferenceValue = hasReferenceValue;
    }

    public String getReferenceValueValid() {
        return referenceValueValid;
    }

    public void setReferenceValueValid(String referenceValueValid) {
        this.referenceValueValid = referenceValueValid;
    }

    public String getReferenceValueSituation() {
        return referenceValueSituation;
    }

    public void setReferenceValueSituation(String referenceValueSituation) {
        this.referenceValueSituation = referenceValueSituation;
    }

    public String getCausantNif() {
        return causantNif;
    }

    public void setCausantNif(String causantNif) {
        this.causantNif = causantNif;
    }

    public String getCausantSubcode() {
        return causantSubcode;
    }

    public void setCausantSubcode(String causantSubcode) {
        this.causantSubcode = causantSubcode;
    }

    public String getAssetNatureDescription() {
        return assetNatureDescription;
    }

    public void setAssetNatureDescription(String assetNatureDescription) {
        this.assetNatureDescription = assetNatureDescription;
    }

    public String getPositionTypeDescription() {
        return positionTypeDescription;
    }

    public void setPositionTypeDescription(String positionTypeDescription) {
        this.positionTypeDescription = positionTypeDescription;
    }

    public BigDecimal getTransmissionValue() {
        return transmissionValue;
    }

    public void setTransmissionValue(BigDecimal transmissionValue) {
        this.transmissionValue = transmissionValue;
    }
}