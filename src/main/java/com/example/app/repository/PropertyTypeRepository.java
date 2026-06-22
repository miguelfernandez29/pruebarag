package com.example.app.repository;

import com.example.app.entity.PropertyType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PropertyTypeRepository extends JpaRepository<PropertyType, Long> {

    List<PropertyType> findByNatureType1AndNatureType2AndInactiveIndicatorAndElementType(
            String natureType1, String natureType2, String inactiveIndicator, String elementType);

    Optional<PropertyType> findByNatureType1AndNatureType2AndTypeCodeAndInactiveIndicatorAndElementType(
            String natureType1, String natureType2, String typeCode, String inactiveIndicator, String elementType);
}