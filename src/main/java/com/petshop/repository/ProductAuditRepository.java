package com.petshop.repository;

import com.petshop.entity.ProductAudit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 商品审核数据访问层
 */
@Repository
public interface ProductAuditRepository extends JpaRepository<ProductAudit, Long> {

    List<ProductAudit> findByProductId(Long productId);

    List<ProductAudit> findByMerchantId(Long merchantId);

    List<ProductAudit> findByAuditStatus(Integer auditStatus);

    Page<ProductAudit> findByAuditStatus(Integer auditStatus, Pageable pageable);

    Page<ProductAudit> findByMerchantId(Long merchantId, Pageable pageable);

    @Query("SELECT pa FROM ProductAudit pa WHERE (:auditType IS NULL OR pa.auditType = :auditType) " +
           "AND (:auditStatus IS NULL OR pa.auditStatus = :auditStatus) " +
           "AND (:merchantId IS NULL OR pa.merchantId = :merchantId)")
    Page<ProductAudit> findByConditions(
            @Param("auditType") Integer auditType,
            @Param("auditStatus") Integer auditStatus,
            @Param("merchantId") Long merchantId,
            Pageable pageable);
}
