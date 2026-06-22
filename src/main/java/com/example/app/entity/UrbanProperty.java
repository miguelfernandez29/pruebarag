package com.example.app.entity;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "GATA_BIENURBA")
public class UrbanProperty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "AAPRESENTA", length = 4)
    private String presentationYear;

    @Column(name = "VFTIPOIMPU", length = 2)
    private String taxType;

    @Column(name = "CDPRESENTA", length = 14)
    private String presentationCode;

    @Column(name = "CDSECUBIEN", length = 3)
    private String assetSequence;

    @Column(name = "CDPROVINCI", length = 2)
    private String provinceCode;

    @Column(name = "CDMUNICIPI", length = 3)
    private String municipalityCode;

    @Column(name = "CDTIPOVIAP", length = 2)
    private String streetTypeCode;

    @Column(name = "TLNOMBVIAP", length = 50)
    private String streetName;

    @Column(name = "TLNUMEVIAP", length = 5)
    private String streetNumber;

    @Column(name = "TLCODIPOST", length = 5)
    private String postalCode;

    @Column(name = "CDPAIS", length = 3)
    private String countryCode;

    @Column(name = "TLREFECATA", length = 20)
    private String cadastralReference;

    @Column(name = "CDTIPOBIEN", length = 2)
    private String propertyType;

    @Column(name = "CDPOSBIEN2", length = 1)
    private String positionType;

    @Column(name = "PCTRANSMIS", precision = 5, scale = 2)
    private BigDecimal transmissionPercentage;

    @Column(name = "NMUNIDADES")
    private Integer units;

    @Column(name = "NMSUPERFIC", precision = 12, scale = 2)
    private BigDecimal surfaceArea;

    @Column(name = "AACONSTRUC")
    private Integer constructionYear;

    @Column(name = "CDSITUACI2", length = 2)
    private String situationCode;

    @Column(name = "ITARRENDAM", length = 1)
    private String rentalIndicator;

    @Column(name = "AACONTARRE")
    private Integer rentalContractYear;

    @Column(name = "ITPROTOFIC", length = 1)
    private String officialProtectionIndicator;

    @Column(name = "ITDESCALIF", length = 1)
    private String disqualificationIndicator;

    @Column(name = "PTMAXVENTA", precision = 15, scale = 2)
    private BigDecimal maxSalePrice;

    @Column(name = "PTDECLARAD", precision = 15, scale = 2)
    private BigDecimal declaredValue;

    @Column(name = "PTCOMPROBA", precision = 15, scale = 2)
    private BigDecimal verifiedValue;

    @Column(name = "ITVIVIHABI", length = 1)
    private String habitualResidenceIndicator;

    @Column(name = "PTVIVIHABI", precision = 15, scale = 2)
    private BigDecimal habitualResidenceValue;

    @Column(name = "CDZONAURBA", length = 3)
    private String urbanZoneCode;

    @Column(name = "VFDUPLICAD", length = 1)
    private String duplicateIndicator;

    @Column(name = "TLESCALERA", length = 2)
    private String stairway;

    @Column(name = "TLPISO", length = 3)
    private String floor;

    @Column(name = "TLPUERTA", length = 3)
    private String door;

    @Column(name = "TLOBSERVAC", length = 200)
    private String observations;

    @Column(name = "PTVALORREF", precision = 15, scale = 2)
    private BigDecimal referenceValue;

    @Column(name = "ITVALORREF", length = 1)
    private String hasReferenceValue;

    @Column(name = "ITVRVALIDO", length = 1)
    private String referenceValueValid;

    public UrbanProperty() {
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

    public String getMunicipalityCode() {
        return municipalityCode;
    }

    public void setMunicipalityCode(String municipalityCode) {
        this.municipalityCode = municipalityCode;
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
}