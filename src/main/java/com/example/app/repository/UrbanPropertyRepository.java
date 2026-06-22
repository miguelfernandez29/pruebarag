package com.example.app.repository;

import com.example.app.entity.UrbanProperty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UrbanPropertyRepository extends JpaRepository<UrbanProperty, Long> {

    Optional<UrbanProperty> findByPresentationYearAndTaxTypeAndPresentationCodeAndAssetSequence(
            String presentationYear, String taxType, String presentationCode, String assetSequence);

    List<UrbanProperty> findByPresentationYearAndTaxTypeAndPresentationCode(
            String presentationYear, String taxType, String presentationCode);

    @Query("SELECT COUNT(u) FROM UrbanProperty u " +
           "WHERE u.presentationYear = :year AND u.taxType = :taxType AND u.presentationCode = :code " +
           "AND u.assetSequence <> :sequence AND u.habitualResidenceIndicator = 'S'")
    Long countOtherHabitualResidences(@Param("year") String presentationYear,
                                       @Param("taxType") String taxType,
                                       @Param("code") String presentationCode,
                                       @Param("sequence") String assetSequence);
}