package com.petshop.repository;

import com.petshop.entity.ProductInspection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 商品质检记录数据访问层
 */
@Repository
public interface ProductInspectionRepository extends JpaRepository<ProductInspection, Long> {

    Optional<ProductInspection> findByInspectionNo(String inspectionNo);

    List<ProductInspection> findByProductId(Long productId);

    List<ProductInspection> findByMerchantId(Long merchantId);

    List<ProductInspection> findByQualityStatus(Integer qualityStatus);

    Page<ProductInspection> findByMerchantId(Long merchantId, Pageable pageable);

    @Query("SELECT p FROM ProductInspection p WHERE (:inspectionNo IS NULL OR p.inspectionNo LIKE %:inspectionNo%) " +
           "AND (:merchantId IS NULL OR p.merchantId = :merchantId) " +
           "AND (:productId IS NULL OR p.productId = :productId) " +
           "AND (:inspectionType IS NULL OR p.inspectionType = :inspectionType) " +
           "AND (:qualityStatus IS NULL OR p.qualityStatus = :qualityStatus)")
    Page<ProductInspection> findByConditions(
            @Param("inspectionNo") String inspectionNo,
            @Param("merchantId") Long merchantId,
            @Param("productId") Long productId,
            @Param("inspectionType") Integer inspectionType,
            @Param("qualityStatus") Integer qualityStatus,
            Pageable pageable);
}
