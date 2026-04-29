package com.petshop.repository;

import com.petshop.entity.AfterSale;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 售后维权数据访问层
 */
@Repository
public interface AfterSaleRepository extends JpaRepository<AfterSale, Long> {

    Optional<AfterSale> findByAfterSaleNo(String afterSaleNo);

    List<AfterSale> findByOrderId(Long orderId);

    List<AfterSale> findByProductId(Long productId);

    List<AfterSale> findByMerchantId(Long merchantId);

    List<AfterSale> findByAfterSaleStatus(Integer afterSaleStatus);

    Page<AfterSale> findByMerchantId(Long merchantId, Pageable pageable);

    Page<AfterSale> findByAfterSaleStatus(Integer afterSaleStatus, Pageable pageable);

    @Query("SELECT a FROM AfterSale a WHERE (:afterSaleNo IS NULL OR a.afterSaleNo LIKE %:afterSaleNo%) " +
           "AND (:merchantId IS NULL OR a.merchantId = :merchantId) " +
           "AND (:afterSaleType IS NULL OR a.afterSaleType = :afterSaleType) " +
           "AND (:afterSaleStatus IS NULL OR a.afterSaleStatus = :afterSaleStatus)")
    Page<AfterSale> findByConditions(
            @Param("afterSaleNo") String afterSaleNo,
            @Param("merchantId") Long merchantId,
            @Param("afterSaleType") Integer afterSaleType,
            @Param("afterSaleStatus") Integer afterSaleStatus,
            Pageable pageable);
}
