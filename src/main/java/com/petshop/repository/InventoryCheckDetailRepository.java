package com.petshop.repository;

import com.petshop.entity.InventoryCheckDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 库存盘点明细数据访问层
 */
@Repository
public interface InventoryCheckDetailRepository extends JpaRepository<InventoryCheckDetail, Long> {

    List<InventoryCheckDetail> findByCheckId(Long checkId);

    List<InventoryCheckDetail> findByCheckIdAndDifferenceTypeIsNotNull(Long checkId);
}
