package com.petshop.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 库存实体类
 */
@Entity
@Table(name = "inventory")
public class Inventory extends BaseEntity {

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "merchant_id", nullable = false)
    private Long merchantId;

    @Column(name = "warehouse_name", length = 100)
    private String warehouseName;

    @Column(name = "warehouse_location")
    private String warehouseLocation;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity = 0;

    @Column(name = "min_stock_warning")
    private Integer minStockWarning = 10;

    @Column(name = "max_stock")
    private Integer maxStock = 1000;

    @Column(name = "last_in_time")
    private LocalDateTime lastInTime;

    @Column(name = "last_out_time")
    private LocalDateTime lastOutTime;

    @Transient
    private Product product;

    @Transient
    private Merchant merchant;

    @Transient
    private Boolean isWarning = false;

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

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getWarehouseLocation() {
        return warehouseLocation;
    }

    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Integer getMinStockWarning() {
        return minStockWarning;
    }

    public void setMinStockWarning(Integer minStockWarning) {
        this.minStockWarning = minStockWarning;
    }

    public Integer getMaxStock() {
        return maxStock;
    }

    public void setMaxStock(Integer maxStock) {
        this.maxStock = maxStock;
    }

    public LocalDateTime getLastInTime() {
        return lastInTime;
    }

    public void setLastInTime(LocalDateTime lastInTime) {
        this.lastInTime = lastInTime;
    }

    public LocalDateTime getLastOutTime() {
        return lastOutTime;
    }

    public void setLastOutTime(LocalDateTime lastOutTime) {
        this.lastOutTime = lastOutTime;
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

    public Boolean getIsWarning() {
        return stockQuantity != null && minStockWarning != null && stockQuantity <= minStockWarning;
    }

    public void setIsWarning(Boolean isWarning) {
        this.isWarning = isWarning;
    }
}
