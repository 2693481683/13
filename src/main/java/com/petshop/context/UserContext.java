package com.petshop.context;

import com.petshop.entity.SysUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * 当前登录用户上下文
 * 用于获取当前登录用户信息
 */
@Component
public class UserContext {

    /**
     * 获取当前认证信息
     */
    public Authentication getAuthentication() {
        return SecurityContextHolder.getContext().getAuthentication();
    }

    /**
     * 获取当前登录用户ID
     * @return 用户ID，如果未登录返回null
     */
    public Long getCurrentUserId() {
        SysUser user = getCurrentUser();
        return user != null ? user.getId() : null;
    }

    /**
     * 获取当前登录用户名
     * @return 用户名，如果未登录返回null
     */
    public String getCurrentUsername() {
        SysUser user = getCurrentUser();
        return user != null ? user.getUsername() : null;
    }

    /**
     * 获取当前登录用户真实姓名
     * @return 真实姓名，如果未登录返回null
     */
    public String getCurrentUserRealName() {
        SysUser user = getCurrentUser();
        return user != null ? user.getRealName() : null;
    }

    /**
     * 获取当前登录用户实体
     * @return SysUser对象，如果未登录或类型不匹配返回null
     */
    public SysUser getCurrentUser() {
        Authentication auth = getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return null;
        }
        Object principal = auth.getPrincipal();
        if (principal instanceof CustomUserDetails) {
            return ((CustomUserDetails) principal).getSysUser();
        }
        return null;
    }

    /**
     * 获取当前登录用户的CustomUserDetails
     * @return CustomUserDetails对象，如果未登录返回null
     */
    public CustomUserDetails getCurrentUserDetails() {
        Authentication auth = getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return null;
        }
        Object principal = auth.getPrincipal();
        if (principal instanceof CustomUserDetails) {
            return (CustomUserDetails) principal;
        }
        return null;
    }

    /**
     * 判断当前用户是否已登录
     */
    public boolean isLoggedIn() {
        return getCurrentUser() != null;
    }

    /**
     * 判断当前用户是否有指定角色
     * @param roleName 角色名称（如 "ADMIN"）
     */
    public boolean hasRole(String roleName) {
        CustomUserDetails userDetails = getCurrentUserDetails();
        if (userDetails == null) {
            return false;
        }
        return userDetails.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_" + roleName));
    }

    /**
     * 判断当前用户是否为管理员
     */
    public boolean isAdmin() {
        return hasRole("ADMIN") || hasRole("SUPER_ADMIN");
    }

    /**
     * 判断当前用户是否为商家管理员
     */
    public boolean isMerchantAdmin() {
        return hasRole("MERCHANT_ADMIN");
    }

    /**
     * 获取当前用户的商家ID
     */
    public Long getCurrentMerchantId() {
        SysUser user = getCurrentUser();
        return user != null ? user.getMerchantId() : null;
    }
}
