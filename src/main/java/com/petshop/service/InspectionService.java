package com.petshop.service;

import com.petshop.entity.InspectionPlan;
import com.petshop.entity.ProductInspection;
import com.petshop.repository.InspectionPlanRepository;
import com.petshop.repository.ProductInspectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

/**
 * 质检维保服务类
 */
@Service
public class InspectionService {

    @Autowired
    private InspectionPlanRepository inspectionPlanRepository;

    @Autowired
    private ProductInspectionRepository productInspectionRepository;

    // ============ 质检方案管理 ============

    /**
     * 查询所有质检方案
     */
    public List<InspectionPlan> findAllPlans() {
        return inspectionPlanRepository.findAll();
    }

    /**
     * 根据类别查询质检方案
     */
    public List<InspectionPlan> findPlansByCategoryId(Long categoryId) {
        return inspectionPlanRepository.findByCategoryId(categoryId);
    }

    /**
     * 保存质检方案
     */
    @Transactional
    public InspectionPlan savePlan(InspectionPlan plan) {
        return inspectionPlanRepository.save(plan);
    }

    /**
     * 删除质检方案
     */
    @Transactional
    public void deletePlan(Long id) {
        inspectionPlanRepository.deleteById(id);
    }

    // ============ 质检记录管理 ============

    /**
     * 分页查询质检记录
     */
    public Page<ProductInspection> findInspections(String inspectionNo, Long merchantId,
                                                     Long productId, Integer inspectionType, 
                                                     Integer qualityStatus, Pageable pageable) {
        return productInspectionRepository.findByConditions(
                inspectionNo, merchantId, productId, inspectionType, qualityStatus, pageable);
    }

    /**
     * 根据ID查询质检记录
     */
    public Optional<ProductInspection> findInspectionById(Long id) {
        return productInspectionRepository.findById(id);
    }

    /**
     * 创建质检记录
     */
    @Transactional
    public ProductInspection createInspection(ProductInspection inspection) {
        inspection.setInspectionNo(generateInspectionNo());
        inspection.setInspectionTime(LocalDateTime.now());
        
        if (inspection.getPlanId() != null) {
            Optional<InspectionPlan> planOpt = inspectionPlanRepository.findById(inspection.getPlanId());
            if (planOpt.isPresent()) {
                InspectionPlan plan = planOpt.get();
                inspection.setNextInspectionTime(calculateNextInspectionTime(plan.getInspectionCycle()));
            }
        }
        
        return productInspectionRepository.save(inspection);
    }

    /**
     * 更新质检记录
     */
    @Transactional
    public ProductInspection updateInspection(ProductInspection inspection) {
        return productInspectionRepository.save(inspection);
    }

    /**
     * 计算下次质检时间
     */
    private LocalDateTime calculateNextInspectionTime(Integer cycle) {
        LocalDateTime now = LocalDateTime.now();
        switch (cycle) {
            case 1:
                return now.plusMonths(1);
            case 2:
                return now.plusMonths(3);
            case 3:
                return now.plusMonths(6);
            case 4:
                return now.plusYears(1);
            default:
                return now.plusMonths(1);
        }
    }

    /**
     * 生成质检单号
     */
    private String generateInspectionNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "INSP" + dateStr;
    }
}
