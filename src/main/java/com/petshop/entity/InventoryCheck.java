package com.petshop.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 库存盘点实体类
 */
@Entity
@Table(name = "inventory_check")
public class InventoryCheck extends BaseEntity {

    @Column(name = "check_no", unique = true, nullable = false, length = 50)
    private String checkNo;

    @Column(name = "merchant_id", nullable = false)
    private Long merchantId;

    @Column(name = "check_type")
    private Integer checkType = 1;

    @Column(name = "check_status")
    private Integer checkStatus = 0;

    @Column(name = "checker_id", nullable = false)
    private Long checkerId;

    @Column(name = "checker_name", length = 50)
    private String checkerName;

    @Column(name = "check_time")
    private LocalDateTime checkTime;

    @Column(name = "total_product_count")
    private Integer totalProductCount = 0;

    @Column(name = "difference_count")
    private Integer differenceCount = 0;

    @Column(name = "report_generated")
    private Integer reportGenerated = 0;

    @Transient
    private Merchant merchant;

    // Getters and Setters
    public String getCheckNo() {
        return checkNo;
    }

    public void setCheckNo(String checkNo) {
        this.checkNo = checkNo;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public Integer getCheckType() {
        return checkType;
    }

    public void setCheckType(Integer checkType) {
        this.checkType = checkType;
    }

    public Integer getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(Integer checkStatus) {
        this.checkStatus = checkStatus;
    }

    public Long getCheckerId() {
        return checkerId;
    }

    public void setCheckerId(Long checkerId) {
        this.checkerId = checkerId;
    }

    public String getCheckerName() {
        return checkerName;
    }

    public void setCheckerName(String checkerName) {
        this.checkerName = checkerName;
    }

    public LocalDateTime getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(LocalDateTime checkTime) {
        this.checkTime = checkTime;
    }

    public Integer getTotalProductCount() {
        return totalProductCount;
    }

    public void setTotalProductCount(Integer totalProductCount) {
        this.totalProductCount = totalProductCount;
    }

    public Integer getDifferenceCount() {
        return differenceCount;
    }

    public void setDifferenceCount(Integer differenceCount) {
        this.differenceCount = differenceCount;
    }

    public Integer getReportGenerated() {
        return reportGenerated;
    }

    public void setReportGenerated(Integer reportGenerated) {
        this.reportGenerated = reportGenerated;
    }

    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
    }
}
