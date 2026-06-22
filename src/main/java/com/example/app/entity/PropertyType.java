package com.example.app.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "GATA_TIPOBIEN")
public class PropertyType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CDNATBIEN1", length = 3)
    private String natureType1;

    @Column(name = "CDNATBIEN2", length = 1)
    private String natureType2;

    @Column(name = "CDTIPOBIEN", length = 2)
    private String typeCode;

    @Column(name = "DSTIPOBIEN", length = 100)
    private String description;

    @Column(name = "ITBAJA", length = 1)
    private String inactiveIndicator;

    @Column(name = "VFBIENELEM", length = 2)
    private String elementType;

    @Column(name = "ITGESTIENS", length = 1)
    private String managementIndicator;

    @Column(name = "FCGESENSMA")
    @Temporal(TemporalType.DATE)
    private Date managementDate;

    public PropertyType() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNatureType1() {
        return natureType1;
    }

    public void setNatureType1(String natureType1) {
        this.natureType1 = natureType1;
    }

    public String getNatureType2() {
        return natureType2;
    }

    public void setNatureType2(String natureType2) {
        this.natureType2 = natureType2;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInactiveIndicator() {
        return inactiveIndicator;
    }

    public void setInactiveIndicator(String inactiveIndicator) {
        this.inactiveIndicator = inactiveIndicator;
    }

    public String getElementType() {
        return elementType;
    }

    public void setElementType(String elementType) {
        this.elementType = elementType;
    }

    public String getManagementIndicator() {
        return managementIndicator;
    }

    public void setManagementIndicator(String managementIndicator) {
        this.managementIndicator = managementIndicator;
    }

    public Date getManagementDate() {
        return managementDate;
    }

    public void setManagementDate(Date managementDate) {
        this.managementDate = managementDate;
    }
}