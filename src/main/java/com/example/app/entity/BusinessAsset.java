package com.example.app.entity;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "GATA_BIENACEM")
public class BusinessAsset {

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

    @Column(name = "ITACTIEMPR", length = 1)
    private String businessActivityIndicator;

    @Column(name = "TLEPIGRAFE", length = 10)
    private String epigraph;

    @Column(name = "TLDESCRIPC", length = 200)
    private String description;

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

    @Column(name = "CDPOSBIEN2", length = 1)
    private String positionType;

    @Column(name = "PCTITULARI", precision = 5, scale = 2)
    private BigDecimal ownershipPercentage;

    @Column(name = "PTDECLARAD", precision = 15, scale = 2)
    private BigDecimal declaredValue;

    @Column(name = "PTCOMPROBA", precision = 15, scale = 2)
    private BigDecimal verifiedValue;

    @Column(name = "ITREDUCCIO", length = 1)
    private String reductionIndicator;

    @Column(name = "ITBIENAFEC", length = 1)
    private String affectedAssetIndicator;

    @Column(name = "TLOBSERVAC", length = 200)
    private String observations;

    public BusinessAsset() {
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

    public String getBusinessActivityIndicator() {
        return businessActivityIndicator;
    }

    public void setBusinessActivityIndicator(String businessActivityIndicator) {
        this.businessActivityIndicator = businessActivityIndicator;
    }

    public String getEpigraph() {
        return epigraph;
    }

    public void setEpigraph(String epigraph) {
        this.epigraph = epigraph;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public String getPositionType() {
        return positionType;
    }

    public void setPositionType(String positionType) {
        this.positionType = positionType;
    }

    public BigDecimal getOwnershipPercentage() {
        return ownershipPercentage;
    }

    public void setOwnershipPercentage(BigDecimal ownershipPercentage) {
        this.ownershipPercentage = ownershipPercentage;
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

    public String getReductionIndicator() {
        return reductionIndicator;
    }

    public void setReductionIndicator(String reductionIndicator) {
        this.reductionIndicator = reductionIndicator;
    }

    public String getAffectedAssetIndicator() {
        return affectedAssetIndicator;
    }

    public void setAffectedAssetIndicator(String affectedAssetIndicator) {
        this.affectedAssetIndicator = affectedAssetIndicator;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}