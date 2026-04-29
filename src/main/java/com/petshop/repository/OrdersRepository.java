package com.petshop.repository;

import com.petshop.entity.Orders;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 订单数据访问层
 */
@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long> {

    Optional<Orders> findByOrderNo(String orderNo);

    List<Orders> findByMerchantId(Long merchantId);

    List<Orders> findByOrderStatus(Integer orderStatus);

    Page<Orders> findByMerchantId(Long merchantId, Pageable pageable);

    Page<Orders> findByOrderStatus(Integer orderStatus, Pageable pageable);

    @Query("SELECT o FROM Orders o WHERE (:orderNo IS NULL OR o.orderNo LIKE %:orderNo%) " +
           "AND (:merchantId IS NULL OR o.merchantId = :merchantId) " +
           "AND (:orderStatus IS NULL OR o.orderStatus = :orderStatus) " +
           "AND (:startTime IS NULL OR o.createTime >= :startTime) " +
           "AND (:endTime IS NULL OR o.createTime <= :endTime)")
    Page<Orders> findByConditions(
            @Param("orderNo") String orderNo,
            @Param("merchantId") Long merchantId,
            @Param("orderStatus") Integer orderStatus,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            Pageable pageable);

    @Query("SELECT COUNT(o) FROM Orders o WHERE o.merchantId = :merchantId AND o.orderStatus IN (3, 4)")
    Long countCompletedOrdersByMerchantId(@Param("merchantId") Long merchantId);

    @Query("SELECT SUM(o.paidAmount) FROM Orders o WHERE o.merchantId = :merchantId AND o.orderStatus IN (3, 4)")
    java.math.BigDecimal sumPaidAmountByMerchantId(@Param("merchantId") Long merchantId);
}
