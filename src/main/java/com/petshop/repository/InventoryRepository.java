package com.petshop.repository;

import com.petshop.entity.Inventory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 库存数据访问层
 */
@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    Optional<Inventory> findByProductIdAndMerchantId(Long productId, Long merchantId);

    List<Inventory> findByMerchantId(Long merchantId);

    List<Inventory> findByProductId(Long productId);

    @Query("SELECT i FROM Inventory i WHERE i.stockQuantity <= i.minStockWarning")
    List<Inventory> findWarningInventory();

    @Query("SELECT i FROM Inventory i WHERE i.merchantId = :merchantId AND i.stockQuantity <= i.minStockWarning")
    List<Inventory> findWarningInventoryByMerchantId(@Param("merchantId") Long merchantId);

    @Query("SELECT i FROM Inventory i WHERE (:productName IS NULL OR EXISTS (SELECT p FROM Product p WHERE p.id = i.productId AND p.productName LIKE %:productName%)) " +
           "AND (:merchantId IS NULL OR i.merchantId = :merchantId) " +
           "AND (:isWarning IS NULL OR (i.stockQuantity <= i.minStockWarning AND :isWarning = true) OR (i.stockQuantity > i.minStockWarning AND :isWarning = false))")
    Page<Inventory> findByConditions(
            @Param("productName") String productName,
            @Param("merchantId") Long merchantId,
            @Param("isWarning") Boolean isWarning,
            Pageable pageable);
}
