package com.petshop.entity;

import javax.persistence.*;

/**
 * 商品质检保养方案实体类
 */
@Entity
@Table(name = "inspection_plan")
public class InspectionPlan extends BaseEntity {

    @Column(name = "plan_name", nullable = false, length = 100)
    private String planName;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @Column(name = "inspection_cycle", nullable = false)
    private Integer inspectionCycle;

    @Column(name = "inspection_items", columnDefinition = "TEXT")
    private String inspectionItems;

    @Column(name = "maintenance_items", columnDefinition = "TEXT")
    private String maintenanceItems;

    @Column(name = "standard_description", columnDefinition = "TEXT")
    private String standardDescription;

    @Column(name = "status")
    private Integer status = 1;

    @Transient
    private ProductCategory category;

    // Getters and Setters
    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Integer getInspectionCycle() {
        return inspectionCycle;
    }

    public void setInspectionCycle(Integer inspectionCycle) {
        this.inspectionCycle = inspectionCycle;
    }

    public String getInspectionItems() {
        return inspectionItems;
    }

    public void setInspectionItems(String inspectionItems) {
        this.inspectionItems = inspectionItems;
    }

    public String getMaintenanceItems() {
        return maintenanceItems;
    }

    public void setMaintenanceItems(String maintenanceItems) {
        this.maintenanceItems = maintenanceItems;
    }

    public String getStandardDescription() {
        return standardDescription;
    }

    public void setStandardDescription(String standardDescription) {
        this.standardDescription = standardDescription;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }
}
