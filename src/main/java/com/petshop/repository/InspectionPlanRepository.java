package com.petshop.repository;

import com.petshop.entity.InspectionPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 质检保养方案数据访问层
 */
@Repository
public interface InspectionPlanRepository extends JpaRepository<InspectionPlan, Long> {

    List<InspectionPlan> findByCategoryId(Long categoryId);

    List<InspectionPlan> findByStatus(Integer status);
}
