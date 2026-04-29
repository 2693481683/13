package com.petshop.repository;

import com.petshop.entity.InventoryCheck;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 库存盘点数据访问层
 */
@Repository
public interface InventoryCheckRepository extends JpaRepository<InventoryCheck, Long> {

    Optional<InventoryCheck> findByCheckNo(String checkNo);

    List<InventoryCheck> findByMerchantId(Long merchantId);

    List<InventoryCheck> findByCheckStatus(Integer checkStatus);

    Page<InventoryCheck> findByMerchantId(Long merchantId, Pageable pageable);

    Page<InventoryCheck> findByCheckStatus(Integer checkStatus, Pageable pageable);
}
