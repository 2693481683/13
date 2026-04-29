package com.petshop.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品实体类
 */
@Entity
@Table(name = "product")
public class Product extends BaseEntity {

    @Column(name = "product_name", nullable = false, length = 200)
    private String productName;

    @Column(name = "product_code", unique = true, nullable = false, length = 50)
    private String productCode;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @Column(name = "merchant_id", nullable = false)
    private Long merchantId;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "original_price", precision = 10, scale = 2)
    private BigDecimal originalPrice;

    @Column(name = "unit", length = 20)
    private String unit;

    @Column(name = "specification", length = 255)
    private String specification;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "main_image")
    private String mainImage;

    @Column(name = "images", columnDefinition = "TEXT")
    private String images;

    @Column(name = "status")
    private Integer status = 0;

    @Column(name = "shelf_time")
    private LocalDateTime shelfTime;

    @Column(name = "off_shelf_time")
    private LocalDateTime offShelfTime;

    @Column(name = "on_shelf_days")
    private Integer onShelfDays = 0;

    @Column(name = "after_sale_count")
    private Integer afterSaleCount = 0;

    @Transient
    private ProductCategory category;

    @Transient
    private Merchant merchant;

    @Transient
    private Inventory inventory;

    // Getters and Setters
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMainImage() {
        return mainImage;
    }

    public void setMainImage(String mainImage) {
        this.mainImage = mainImage;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public LocalDateTime getShelfTime() {
        return shelfTime;
    }

    public void setShelfTime(LocalDateTime shelfTime) {
        this.shelfTime = shelfTime;
    }

    public LocalDateTime getOffShelfTime() {
        return offShelfTime;
    }

    public void setOffShelfTime(LocalDateTime offShelfTime) {
        this.offShelfTime = offShelfTime;
    }

    public Integer getOnShelfDays() {
        return onShelfDays;
    }

    public void setOnShelfDays(Integer onShelfDays) {
        this.onShelfDays = onShelfDays;
    }

    public Integer getAfterSaleCount() {
        return afterSaleCount;
    }

    public void setAfterSaleCount(Integer afterSaleCount) {
        this.afterSaleCount = afterSaleCount;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public Merchant getMerchant() {
        return merchant;
    }

    public void setMerchant(Merchant merchant) {
        this.merchant = merchant;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
}
