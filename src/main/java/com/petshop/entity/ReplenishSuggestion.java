package com.petshop.entity;

import javax.persistence.*;

/**
 * 补货建议实体类
 */
@Entity
@Table(name = "replenish_suggestion")
public class ReplenishSuggestion extends BaseEntity {

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "merchant_id", nullable = false)
    private Long merchantId;

    @Column(name = "current_stock", nullable = false)
    private Integer currentStock;

    @Column(name = "min_stock_warning", nullable = false)
    private Integer minStockWarning;

    @Column(name = "suggest_quantity")
    private Integer suggestQuantity;

    @Column(name = "suggest_reason", length = 255)
    private String suggestReason;

    @Column(name = "status")
    private Integer status = 0;

    @Transient
    private Product product;

    @Transient
    private Merchant merchant;

    // Getters and Setters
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

    public Integer getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(Integer currentStock) {
        this.currentStock = currentStock;
    }

    public Integer getMinStockWarning() {
        return minStockWarning;
    }

    public void setMinStockWarning(Integer minStockWarning) {
        this.minStockWarning = minStockWarning;
    }

    public Integer getSuggestQuantity() {
        return suggestQuantity;
    }

    public void setSuggestQuantity(Integer suggestQuantity) {
        this.suggestQuantity = suggestQuantity;
    }

    public String getSuggestReason() {
        return suggestReason;
    }

    public void setSuggestReason(String suggestReason) {
        this.suggestReason = suggestReason;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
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
}
