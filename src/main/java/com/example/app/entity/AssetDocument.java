package com.example.app.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "GATA_BIENDOCU")
public class AssetDocument {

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

    @Column(name = "CDNATBIEN2", length = 1)
    private String assetNature;

    @Column(name = "CDPOSBIEN2", length = 1)
    private String positionType;

    @Column(name = "PCTRANSMIS", precision = 5, scale = 2)
    private BigDecimal transmissionPercentage;

    @Column(name = "PTDECLARAD", precision = 15, scale = 2)
    private BigDecimal declaredValue;

    @Column(name = "PTCOMPROBA", precision = 15, scale = 2)
    private BigDecimal verifiedValue;

    @Column(name = "CDSITBIHE2", length = 2)
    private String situationCode;

    @Column(name = "CDSECUACEM", length = 3)
    private String businessAssetSequence;

    @Column(name = "IDCOMPROBA", length = 20)
    private String verificationId;

    @Column(name = "ITCONFORME", length = 1)
    private String conformityIndicator;

    @Column(name = "FCCOMPROBA")
    @Temporal(TemporalType.DATE)
    private Date verificationDate;

    @Column(name = "NMVALORACI")
    private Long valuationNumber;

    @Column(name = "PTVALORREF", precision = 15, scale = 2)
    private BigDecimal referenceValue;

    @Column(name = "ITVALORREF", length = 1)
    private String hasReferenceValue;

    @Column(name = "ITVRVALIDO", length = 1)
    private String referenceValueValid;

    @Column(name = "CDSITUVREF", length = 2)
    private String referenceValueSituation;

    @Column(name = "CDNIFCAUSA", length = 9)
    private String causantNif;

    @Column(name = "CDSUBCAUSA", length = 2)
    private String causantSubcode;

    public AssetDocument() {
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
}