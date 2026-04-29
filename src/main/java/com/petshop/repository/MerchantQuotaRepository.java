package com.petshop.repository;

import com.petshop.entity.MerchantQuota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 商家经营额度数据访问层
 */
@Repository
public interface MerchantQuotaRepository extends JpaRepository<MerchantQuota, Long> {

    List<MerchantQuota> findByMerchantId(Long merchantId);

    Optional<MerchantQuota> findByMerchantIdAndQuotaTypeAndQuotaYearAndQuotaMonth(
            Long merchantId, Integer quotaType, Integer quotaYear, Integer quotaMonth);

    @Query("SELECT m FROM MerchantQuota m WHERE m.merchantId = :merchantId AND m.quotaType = :quotaType " +
           "AND (m.quotaYear = :quotaYear OR :quotaYear IS NULL) " +
           "AND (m.quotaMonth = :quotaMonth OR :quotaMonth IS NULL)")
    List<MerchantQuota> findByMerchantIdAndQuotaTypeAndYearAndMonth(
            @Param("merchantId") Long merchantId,
            @Param("quotaType") Integer quotaType,
            @Param("quotaYear") Integer quotaYear,
            @Param("quotaMonth") Integer quotaMonth);
}
