package com.petshop.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 商品质检记录实体类
 */
@Entity
@Table(name = "product_inspection")
public class ProductInspection extends BaseEntity {

    @Column(name = "inspection_no", unique = true, nullable = false, length = 50)
    private String inspectionNo;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "merchant_id", nullable = false)
    private Long merchantId;

    @Column(name = "plan_id")
    private Long planId;

    @Column(name = "inspection_type", nullable = false)
    private Integer inspectionType;

    @Column(name = "inspection_time")
    private LocalDateTime inspectionTime;

    @Column(name = "inspector_id")
    private Long inspectorId;

    @Column(name = "inspector_name", length = 50)
    private String inspectorName;

    @Column(name = "quality_status", nullable = false)
    private Integer qualityStatus;

    @Column(name = "inspection_result", columnDefinition = "TEXT")
    private String inspectionResult;

    @Column(name = "inspection_items", columnDefinition = "TEXT")
    private String inspectionItems;

    @Column(name = "next_inspection_time")
    private LocalDateTime nextInspectionTime;

    @Column(name = "remark", columnDefinition = "TEXT")
    private String remark;

    @Transient
    private Product product;

    @Transient
    private Merchant merchant;

    @Transient
    private InspectionPlan plan;

    // Getters and Setters
    public String getInspectionNo() {
        return inspectionNo;
    }

    public void setInspectionNo(String inspectionNo) {
        this.inspectionNo = inspectionNo;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public Integer getInspectionType() {
        return inspectionType;
    }

    public void setInspectionType(Integer inspectionType) {
        this.inspectionType = inspectionType;
    }

    public LocalDateTime getInspectionTime() {
        return inspectionTime;
    }

    public void setInspectionTime(LocalDateTime inspectionTime) {
        this.inspectionTime = inspectionTime;
    }

    public Long getInspectorId() {
        return inspectorId;
    }

    public void setInspectorId(Long inspectorId) {
        this.inspectorId = inspectorId;
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public void setInspectorName(String inspectorName) {
        this.inspectorName = inspectorName;
    }

    public Integer getQualityStatus() {
        return qualityStatus;
    }

    public void setQualityStatus(Integer qualityStatus) {
        this.qualityStatus = qualityStatus;
    }

    public String getInspectionResult() {
        return inspectionResult;
    }

    public void setInspectionResult(String inspectionResult) {
        this.inspectionResult = inspectionResult;
    }

    public String getInspectionItems() {
        return inspectionItems;
    }

    public void setInspectionItems(String inspectionItems) {
        this.inspectionItems = inspectionItems;
    }

    public LocalDateTime getNextInspectionTime() {
        return nextInspectionTime;
    }

    public void setNextInspectionTime(LocalDateTime nextInspectionTime) {
        this.nextInspectionTime = nextInspectionTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
    }

    public InspectionPlan getPlan() {
        return plan;
    }

    public void setPlan(InspectionPlan plan) {
        this.plan = plan;
    }
}
