package com.example.app.repository;

import com.example.app.entity.AssetDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssetDocumentRepository extends JpaRepository<AssetDocument, Long> {

    List<AssetDocument> findByPresentationYearAndTaxTypeAndPresentationCode(
            String presentationYear, String taxType, String presentationCode);

    List<AssetDocument> findByPresentationYearAndTaxTypeAndPresentationCodeAndCausantNifAndCausantSubcode(
            String presentationYear, String taxType, String presentationCode,
            String causantNif, String causantSubcode);

    Optional<AssetDocument> findByPresentationYearAndTaxTypeAndPresentationCodeAndAssetSequence(
            String presentationYear, String taxType, String presentationCode, String assetSequence);

    @Query("SELECT COALESCE(MAX(CAST(a.assetSequence AS integer)), 0) FROM AssetDocument a " +
           "WHERE a.presentationYear = :year AND a.taxType = :taxType AND a.presentationCode = :code")
    Integer findMaxAssetSequence(@Param("year") String presentationYear,
                                 @Param("taxType") String taxType,
                                 @Param("code") String presentationCode);

    @Query("SELECT COUNT(a) FROM AssetDocument a " +
           "WHERE a.presentationYear = :year AND a.taxType = :taxType AND a.presentationCode = :code " +
           "AND a.assetSequence = :sequence")
    Long countByKey(@Param("year") String presentationYear,
                    @Param("taxType") String taxType,
                    @Param("code") String presentationCode,
                    @Param("sequence") String assetSequence);
}