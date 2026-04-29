package com.petshop.repository;

import com.petshop.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 发货配送数据访问层
 */
@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    Optional<Delivery> findByDeliveryNo(String deliveryNo);

    Optional<Delivery> findByOrderId(Long orderId);

    List<Delivery> findByMerchantId(Long merchantId);

    List<Delivery> findByDeliveryStatus(Integer deliveryStatus);
}
