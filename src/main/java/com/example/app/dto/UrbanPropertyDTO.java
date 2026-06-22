package com.example.app.dto;

import javax.validation.constraints.*;
import java.math.BigDecimal;

public class UrbanPropertyDTO {

    private Long id;

    @NotBlank(message = "Presentation year is required")
    private String presentationYear;

    @NotBlank(message = "Tax type is required")
    private String taxType;

    @NotBlank(message = "Presentation code is required")
    private String presentationCode;

    private String assetSequence;

    @NotBlank(message = "Province code is required")
    @Size(min = 2, max = 2, message = "Province code must be 2 characters")
    private String provinceCode;

    private String provinceDescription;

    @NotBlank(message = "Municipality code is required")
    @Size(min = 3, max = 3, message = "Municipality code must be 3 characters")
    private String municipalityCode;

    private String municipalityDescription;

    @Size(max = 2, message = "Street type code must be at most 2 characters")
    private String streetTypeCode;

    @Size(max = 50, message = "Street name must be at most 50 characters")
    private String streetName;

    @Size(max = 5, message = "Street number must be at most 5 characters")
    private String streetNumber;

    @Size(max = 5, message = "Postal code must be at most 5 characters")
    private String postalCode;

    private String countryCode;

    @Size(max = 20, message = "Cadastral reference must be at most 20 characters")
    private String cadastralReference;

    @NotBlank(message = "Property type is required")
    @Size(max = 2, message = "Property type must be at most 2 characters")
    private String propertyType;

    private String propertyTypeDescription;

    @Pattern(regexp = "[PG]?", message = "Position type must be P or G")
    private String positionType;

    @DecimalMin(value = "0.01", message = "Transmission percentage must be greater than 0")
    @DecimalMax(value = "100.00", message = "Transmission percentage cannot exceed 100")
    private BigDecimal transmissionPercentage;

    @Min(value = 1, message = "Units must be at least 1")
    private Integer units;

    @DecimalMin(value = "0.00", message = "Surface area cannot be negative")
    private BigDecimal surfaceArea;

    @Min(value = 1500, message = "Construction year must be at least 1500")
    private Integer constructionYear;

    private String situationCode;
    private String situationDescription;

    @Pattern(regexp = "[SN]?", message = "Rental indicator must be S or N")
    private String rentalIndicator;

    private Integer rentalContractYear;

    @Pattern(regexp = "[SN]?", message = "Official protection indicator must be S or N")
    private String officialProtectionIndicator;

    @Pattern(regexp = "[SN]?", message = "Disqualification indicator must be S or N")
    private String disqualificationIndicator;

    @DecimalMin(value = "0.00", message = "Max sale price cannot be negative")
    private BigDecimal maxSalePrice;

    @NotNull(message = "Declared value is required")
    @DecimalMin(value = "0.01", message = "Declared value must be greater than 0")
    private BigDecimal declaredValue;

    @DecimalMin(value = "0.00", message = "Verified value cannot be negative")
    private BigDecimal verifiedValue;

    @Pattern(regexp = "[SN]?", message = "Habitual residence indicator must be S or N")
    private String habitualResidenceIndicator;

    @DecimalMin(value = "0.00", message = "Habitual residence value cannot be negative")
    private BigDecimal habitualResidenceValue;

    private String urbanZoneCode;
    private String duplicateIndicator;
    private String stairway;
    private String floor;
    private String door;
    private String observations;
    private BigDecimal referenceValue;
    private String hasReferenceValue;
    private String referenceValueValid;
    private BigDecimal transmissionValue;

    public UrbanPropertyDTO() {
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

    public String getProvinceCode() {
        return provinceCode;
    }

    public void setProvinceCode(String provinceCode) {
        this.provinceCode = provinceCode;
    }

    public String getProvinceDescription() {
        return provinceDescription;
    }

    public void setProvinceDescription(String provinceDescription) {
        this.provinceDescription = provinceDescription;
    }

    public String getMunicipalityCode() {
        return municipalityCode;
    }

    public void setMunicipalityCode(String municipalityCode) {
        this.municipalityCode = municipalityCode;
    }

    public String getMunicipalityDescription() {
        return municipalityDescription;
    }

    public void setMunicipalityDescription(String municipalityDescription) {
        this.municipalityDescription = municipalityDescription;
    }

    public String getStreetTypeCode() {
        return streetTypeCode;
    }

    public void setStreetTypeCode(String streetTypeCode) {
        this.streetTypeCode = streetTypeCode;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getStreetNumber() {
        return streetNumber;
    }

    public void setStreetNumber(String streetNumber) {
        this.streetNumber = streetNumber;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCadastralReference() {
        return cadastralReference;
    }

    public void setCadastralReference(String cadastralReference) {
        this.cadastralReference = cadastralReference;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getPropertyTypeDescription() {
        return propertyTypeDescription;
    }

    public void setPropertyTypeDescription(String propertyTypeDescription) {
        this.propertyTypeDescription = propertyTypeDescription;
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

    public Integer getUnits() {
        return units;
    }

    public void setUnits(Integer units) {
        this.units = units;
    }

    public BigDecimal getSurfaceArea() {
        return surfaceArea;
    }

    public void setSurfaceArea(BigDecimal surfaceArea) {
        this.surfaceArea = surfaceArea;
    }

    public Integer getConstructionYear() {
        return constructionYear;
    }

    public void setConstructionYear(Integer constructionYear) {
        this.constructionYear = constructionYear;
    }

    public String getSituationCode() {
        return situationCode;
    }

    public void setSituationCode(String situationCode) {
        this.situationCode = situationCode;
    }

    public String getSituationDescription() {
        return situationDescription;
    }

    public void setSituationDescription(String situationDescription) {
        this.situationDescription = situationDescription;
    }

    public String getRentalIndicator() {
        return rentalIndicator;
    }

    public void setRentalIndicator(String rentalIndicator) {
        this.rentalIndicator = rentalIndicator;
    }

    public Integer getRentalContractYear() {
        return rentalContractYear;
    }

    public void setRentalContractYear(Integer rentalContractYear) {
        this.rentalContractYear = rentalContractYear;
    }

    public String getOfficialProtectionIndicator() {
        return officialProtectionIndicator;
    }

    public void setOfficialProtectionIndicator(String officialProtectionIndicator) {
        this.officialProtectionIndicator = officialProtectionIndicator;
    }

    public String getDisqualificationIndicator() {
        return disqualificationIndicator;
    }

    public void setDisqualificationIndicator(String disqualificationIndicator) {
        this.disqualificationIndicator = disqualificationIndicator;
    }

    public BigDecimal getMaxSalePrice() {
        return maxSalePrice;
    }

    public void setMaxSalePrice(BigDecimal maxSalePrice) {
        this.maxSalePrice = maxSalePrice;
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

    public String getHabitualResidenceIndicator() {
        return habitualResidenceIndicator;
    }

    public void setHabitualResidenceIndicator(String habitualResidenceIndicator) {
        this.habitualResidenceIndicator = habitualResidenceIndicator;
    }

    public BigDecimal getHabitualResidenceValue() {
        return habitualResidenceValue;
    }

    public void setHabitualResidenceValue(BigDecimal habitualResidenceValue) {
        this.habitualResidenceValue = habitualResidenceValue;
    }

    public String getUrbanZoneCode() {
        return urbanZoneCode;
    }

    public void setUrbanZoneCode(String urbanZoneCode) {
        this.urbanZoneCode = urbanZoneCode;
    }

    public String getDuplicateIndicator() {
        return duplicateIndicator;
    }

    public void setDuplicateIndicator(String duplicateIndicator) {
        this.duplicateIndicator = duplicateIndicator;
    }

    public String getStairway() {
        return stairway;
    }

    public void setStairway(String stairway) {
        this.stairway = stairway;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public String getDoor() {
        return door;
    }

    public void setDoor(String door) {
        this.door = door;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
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

    public BigDecimal getTransmissionValue() {
        return transmissionValue;
    }

    public void setTransmissionValue(BigDecimal transmissionValue) {
        this.transmissionValue = transmissionValue;
    }
}