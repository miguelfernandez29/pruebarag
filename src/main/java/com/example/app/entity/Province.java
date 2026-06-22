package com.example.app.entity;

import javax.persistence.*;

@Entity
@Table(name = "SUCA_PROVINCIA")
public class Province {

    @Id
    @Column(name = "CDPROVINCI", length = 2)
    private String code;

    @Column(name = "DSPROVINCI", length = 50)
    private String description;

    public Province() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}