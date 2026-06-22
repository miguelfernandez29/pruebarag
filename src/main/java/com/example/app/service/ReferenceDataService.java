package com.example.app.service;

import com.example.app.entity.*;
import com.example.app.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ReferenceDataService {

    private final ProvinceRepository provinceRepository;
    private final MunicipalityRepository municipalityRepository;
    private final GenericDataRepository genericDataRepository;
    private final PropertyTypeRepository propertyTypeRepository;

    public ReferenceDataService(ProvinceRepository provinceRepository,
                                MunicipalityRepository municipalityRepository,
                                GenericDataRepository genericDataRepository,
                                PropertyTypeRepository propertyTypeRepository) {
        this.provinceRepository = provinceRepository;
        this.municipalityRepository = municipalityRepository;
        this.genericDataRepository = genericDataRepository;
        this.propertyTypeRepository = propertyTypeRepository;
    }

    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }

    public Optional<Province> getProvinceByCode(String code) {
        return provinceRepository.findById(code);
    }

    public List<Municipality> getMunicipalitiesByProvince(String provinceCode) {
        return municipalityRepository.findByProvinceCode(provinceCode);
    }

    public Optional<Municipality> getMunicipalityByCode(String provinceCode, String municipalityCode) {
        return municipalityRepository.findByProvinceCodeAndCode(provinceCode, municipalityCode);
    }

    public List<GenericData> getAssetNatures() {
        return genericDataRepository.findByDataType("110");
    }

    public List<GenericData> getPositionTypes() {
        return genericDataRepository.findByDataType("104");
    }

    public List<PropertyType> getUrbanPropertyTypes() {
        return propertyTypeRepository.findByNatureType1AndNatureType2AndInactiveIndicatorAndElementType(
                "110", "U", "N", "BI");
    }

    public List<PropertyType> getRuralPropertyTypes() {
        return propertyTypeRepository.findByNatureType1AndNatureType2AndInactiveIndicatorAndElementType(
                "110", "R", "N", "BI");
    }

    public Optional<GenericData> getGenericDataByTypeAndCode(String dataType, String dataCode) {
        return genericDataRepository.findByDataTypeAndDataCode(dataType, dataCode);
    }
}