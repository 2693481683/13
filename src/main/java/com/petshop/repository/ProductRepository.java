package com.petshop.repository;

import com.petshop.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 商品数据访问层
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByProductCode(String productCode);

    boolean existsByProductCode(String productCode);

    List<Product> findByMerchantId(Long merchantId);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByStatus(Integer status);

    Page<Product> findByStatus(Integer status, Pageable pageable);

    Page<Product> findByMerchantId(Long merchantId, Pageable pageable);

    Page<Product> findByMerchantIdAndStatus(Long merchantId, Integer status, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE (:productName IS NULL OR p.productName LIKE %:productName%) " +
           "AND (:merchantId IS NULL OR p.merchantId = :merchantId) " +
           "AND (:categoryId IS NULL OR p.categoryId = :categoryId) " +
           "AND (:status IS NULL OR p.status = :status)")
    Page<Product> findByConditions(
            @Param("productName") String productName,
            @Param("merchantId") Long merchantId,
            @Param("categoryId") Long categoryId,
            @Param("status") Integer status,
            Pageable pageable);
}
