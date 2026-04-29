package com.petshop.entity;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 商家经营额度配置实体类
 */
@Entity
@Table(name = "merchant_quota")
public class MerchantQuota extends BaseEntity {

    @Column(name = "merchant_id", nullable = false)
    private Long merchantId;

    @Column(name = "quota_type", nullable = false)
    private Integer quotaType;

    @Column(name = "quota_year")
    private Integer quotaYear;

    @Column(name = "quota_month")
    private Integer quotaMonth;

    @Column(name = "total_quota", nullable = false, precision = 15, scale = 2)
    private BigDecimal totalQuota;

    @Column(name = "used_quota", precision = 15, scale = 2)
    private BigDecimal usedQuota = BigDecimal.ZERO;

    @Column(name = "warning_threshold", precision = 5, scale = 2)
    private BigDecimal warningThreshold = new BigDecimal("80.00");

    @Column(name = "status")
    private Integer status = 1;

    @Transient
    private Merchant merchant;

    // Getters and Setters
    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public Integer getQuotaType() {
        return quotaType;
    }

    public void setQuotaType(Integer quotaType) {
        this.quotaType = quotaType;
    }

    public Integer getQuotaYear() {
        return quotaYear;
    }

    public void setQuotaYear(Integer quotaYear) {
        this.quotaYear = quotaYear;
    }

    public Integer getQuotaMonth() {
        return quotaMonth;
    }

    public void setQuotaMonth(Integer quotaMonth) {
        this.quotaMonth = quotaMonth;
    }

    public BigDecimal getTotalQuota() {
        return totalQuota;
    }

    public void setTotalQuota(BigDecimal totalQuota) {
        this.totalQuota = totalQuota;
    }

    public BigDecimal getUsedQuota() {
        return usedQuota;
    }

    public void setUsedQuota(BigDecimal usedQuota) {
        this.usedQuota = usedQuota;
    }

    public BigDecimal getWarningThreshold() {
        return warningThreshold;
    }

    public void setWarningThreshold(BigDecimal warningThreshold) {
        this.warningThreshold = warningThreshold;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
    }
}
