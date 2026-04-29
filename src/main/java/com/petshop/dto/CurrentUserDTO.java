package com.petshop.dto;

import java.io.Serializable;

/**
 * 当前登录用户信息DTO
 * 用于传递到前端页面
 */
public class CurrentUserDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String username;
    private String realName;
    private Long merchantId;
    private String merchantName;
    private Integer unreadCount;
    private boolean isAdmin;
    private boolean isMerchantAdmin;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }

    public Integer getUnreadCount() {
        return unreadCount;
    }

    public void setUnreadCount(Integer unreadCount) {
        this.unreadCount = unreadCount;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public boolean isMerchantAdmin() {
        return isMerchantAdmin;
    }

    public void setMerchantAdmin(boolean merchantAdmin) {
        isMerchantAdmin = merchantAdmin;
    }
}
