package com.example.app.config;

import com.example.app.entity.*;
import com.example.app.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProvinceRepository provinceRepository;
    private final MunicipalityRepository municipalityRepository;
    private final GenericDataRepository genericDataRepository;
    private final PropertyTypeRepository propertyTypeRepository;

    public DataInitializer(ProvinceRepository provinceRepository,
                           MunicipalityRepository municipalityRepository,
                           GenericDataRepository genericDataRepository,
                           PropertyTypeRepository propertyTypeRepository) {
        this.provinceRepository = provinceRepository;
        this.municipalityRepository = municipalityRepository;
        this.genericDataRepository = genericDataRepository;
        this.propertyTypeRepository = propertyTypeRepository;
    }

    @Override
    public void run(String... args) {
        initializeProvinces();
        initializeMunicipalities();
        initializeGenericData();
        initializePropertyTypes();
    }

    private void initializeProvinces() {
        if (provinceRepository.count() == 0) {
            saveProvince("01", "Álava");
            saveProvince("02", "Albacete");
            saveProvince("03", "Alicante");
            saveProvince("04", "Almería");
            saveProvince("05", "Ávila");
            saveProvince("06", "Badajoz");
            saveProvince("07", "Baleares");
            saveProvince("08", "Barcelona");
            saveProvince("09", "Burgos");
            saveProvince("10", "Cáceres");
            saveProvince("11", "Cádiz");
            saveProvince("12", "Castellón");
            saveProvince("13", "Ciudad Real");
            saveProvince("14", "Córdoba");
            saveProvince("15", "A Coruña");
            saveProvince("16", "Cuenca");
            saveProvince("17", "Girona");
            saveProvince("18", "Granada");
            saveProvince("19", "Guadalajara");
            saveProvince("20", "Guipúzcoa");
            saveProvince("21", "Huelva");
            saveProvince("22", "Huesca");
            saveProvince("23", "Jaén");
            saveProvince("24", "León");
            saveProvince("25", "Lleida");
            saveProvince("26", "La Rioja");
            saveProvince("27", "Lugo");
            saveProvince("28", "Madrid");
            saveProvince("29", "Málaga");
            saveProvince("30", "Murcia");
            saveProvince("31", "Navarra");
            saveProvince("32", "Ourense");
            saveProvince("33", "Asturias");
            saveProvince("34", "Palencia");
            saveProvince("35", "Las Palmas");
            saveProvince("36", "Pontevedra");
            saveProvince("37", "Salamanca");
            saveProvince("38", "Santa Cruz de Tenerife");
            saveProvince("39", "Cantabria");
            saveProvince("40", "Segovia");
            saveProvince("41", "Sevilla");
            saveProvince("42", "Soria");
            saveProvince("43", "Tarragona");
            saveProvince("44", "Teruel");
            saveProvince("45", "Toledo");
            saveProvince("46", "Valencia");
            saveProvince("47", "Valladolid");
            saveProvince("48", "Vizcaya");
            saveProvince("49", "Zamora");
            saveProvince("50", "Zaragoza");
            saveProvince("51", "Ceuta");
            saveProvince("52", "Melilla");
        }
    }

    private void saveProvince(String code, String description) {
        Province province = new Province();
        province.setCode(code);
        province.setDescription(description);
        provinceRepository.save(province);
    }

    private void initializeMunicipalities() {
        if (municipalityRepository.count() == 0) {
            saveMunicipality("28", "001", "Acebeda (La)");
            saveMunicipality("28", "002", "Ajalvir");
            saveMunicipality("28", "003", "Alameda del Valle");
            saveMunicipality("28", "004", "Álamo (El)");
            saveMunicipality("28", "005", "Alcalá de Henares");
            saveMunicipality("28", "006", "Alcobendas");
            saveMunicipality("28", "007", "Alcorcón");
            saveMunicipality("28", "008", "Aldea del Fresno");
            saveMunicipality("28", "009", "Algete");
            saveMunicipality("28", "010", "Alpedrete");
            saveMunicipality("28", "079", "Madrid");
            saveMunicipality("28", "074", "Leganés");
            saveMunicipality("28", "058", "Getafe");
            saveMunicipality("28", "057", "Fuenlabrada");
            saveMunicipality("28", "092", "Móstoles");
            saveMunicipality("28", "106", "Parla");
            saveMunicipality("28", "115", "Pozuelo de Alarcón");
            saveMunicipality("28", "148", "Torrejón de Ardoz");
        }
    }

    private void saveMunicipality(String provinceCode, String code, String description) {
        Municipality municipality = new Municipality();
        municipality.setProvinceCode(provinceCode);
        municipality.setCode(code);
        municipality.setDescription(description);
        municipalityRepository.save(municipality);
    }

    private void initializeGenericData() {
        if (genericDataRepository.count() == 0) {
            saveGenericData("110", "U", "Urbano", "Bien Urbano");
            saveGenericData("110", "R", "Rústico", "Bien Rústico");
            saveGenericData("110", "T", "Otros", "Otros Bienes");
            saveGenericData("110", "A", "Act.Emp.", "Actividad Empresarial");
            saveGenericData("110", "C", "Cta.Bca.", "Cuenta Bancaria");
            saveGenericData("110", "V", "Val.Cot.", "Valores Cotizados");
            saveGenericData("110", "N", "Val.NoCot", "Valores No Cotizados");
            saveGenericData("110", "G", "Vehículo", "Vehículo");

            saveGenericData("104", "P", "Pleno", "Pleno Dominio");
            saveGenericData("104", "G", "Ganancial", "Ganancial");
        }
    }

    private void saveGenericData(String dataType, String dataCode, String abbreviation, String description) {
        GenericData data = new GenericData();
        data.setDataType(dataType);
        data.setDataCode(dataCode);
        data.setAbbreviation(abbreviation);
        data.setDescription(description);
        genericDataRepository.save(data);
    }

    private void initializePropertyTypes() {
        if (propertyTypeRepository.count() == 0) {
            savePropertyType("110", "U", "VI", "Vivienda Individual", "N", "BI", "S");
            savePropertyType("110", "U", "VU", "Vivienda Unifamiliar", "N", "BI", "S");
            savePropertyType("110", "U", "VH", "Vivienda Habitual", "N", "BI", "S");
            savePropertyType("110", "U", "PG", "Plaza de Garaje", "N", "BI", "S");
            savePropertyType("110", "U", "CT", "Cuarto Trastero", "N", "BI", "S");
            savePropertyType("110", "U", "LO", "Local Comercial", "N", "BI", "N");
            savePropertyType("110", "U", "OF", "Oficina", "N", "BI", "N");
            savePropertyType("110", "U", "NA", "Nave Industrial", "N", "BI", "N");
            savePropertyType("110", "U", "SO", "Solar", "N", "BI", "N");
            savePropertyType("110", "U", "OT", "Otros", "N", "BI", "N");

            savePropertyType("110", "R", "FI", "Finca Rústica", "N", "BI", "N");
            savePropertyType("110", "R", "PA", "Parcela Agrícola", "N", "BI", "N");
            savePropertyType("110", "R", "TE", "Terreno", "N", "BI", "N");
            savePropertyType("110", "R", "MO", "Monte", "N", "BI", "N");
            savePropertyType("110", "R", "OT", "Otros", "N", "BI", "N");
        }
    }

    private void savePropertyType(String natureType1, String natureType2, String typeCode,
                                   String description, String inactiveIndicator,
                                   String elementType, String managementIndicator) {
        PropertyType propertyType = new PropertyType();
        propertyType.setNatureType1(natureType1);
        propertyType.setNatureType2(natureType2);
        propertyType.setTypeCode(typeCode);
        propertyType.setDescription(description);
        propertyType.setInactiveIndicator(inactiveIndicator);
        propertyType.setElementType(elementType);
        propertyType.setManagementIndicator(managementIndicator);
        propertyTypeRepository.save(propertyType);
    }
}