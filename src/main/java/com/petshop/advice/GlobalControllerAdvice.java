package com.petshop.advice;

import com.petshop.constant.OrderStatus;
import com.petshop.constant.ProductStatus;
import com.petshop.constant.AuditStatus;
import com.petshop.constant.ApprovalStatus;
import com.petshop.constant.AfterSaleStatus;
import com.petshop.constant.NotificationType;
import com.petshop.context.CustomUserDetails;
import com.petshop.context.UserContext;
import com.petshop.dto.CurrentUserDTO;
import com.petshop.entity.SysUser;
import com.petshop.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * 全局控制器增强
 * 自动注入当前用户信息和状态字典到所有视图
 */
@ControllerAdvice(basePackages = "com.petshop.controller")
public class GlobalControllerAdvice {

    @Autowired
    private UserContext userContext;

    @Autowired
    private NotificationService notificationService;

    /**
     * 注入当前登录用户信息
     */
    @ModelAttribute
    public void addCurrentUser(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        if (userDetails != null) {
            CurrentUserDTO currentUser = new CurrentUserDTO();
            SysUser user = userDetails.getSysUser();
            
            currentUser.setId(user.getId());
            currentUser.setUsername(user.getUsername());
            currentUser.setRealName(user.getRealName());
            currentUser.setMerchantId(user.getMerchantId());
            currentUser.setAdmin(userContext.isAdmin());
            currentUser.setMerchantAdmin(userContext.isMerchantAdmin());
            
            try {
                currentUser.setUnreadCount(notificationService.countUnread(user.getId()));
            } catch (Exception e) {
                currentUser.setUnreadCount(0);
            }
            
            model.addAttribute("currentUser", currentUser);
        }
    }

    /**
     * 注入订单状态字典
     */
    @ModelAttribute("orderStatusDict")
    public OrderStatus[] getOrderStatusDict() {
        return OrderStatus.values();
    }

    /**
     * 注入商品状态字典
     */
    @ModelAttribute("productStatusDict")
    public ProductStatus[] getProductStatusDict() {
        return ProductStatus.values();
    }

    /**
     * 注入审核状态字典
     */
    @ModelAttribute("auditStatusDict")
    public AuditStatus[] getAuditStatusDict() {
        return AuditStatus.values();
    }

    /**
     * 注入审批状态字典
     */
    @ModelAttribute("approvalStatusDict")
    public ApprovalStatus[] getApprovalStatusDict() {
        return ApprovalStatus.values();
    }

    /**
     * 注入售后状态字典
     */
    @ModelAttribute("afterSaleStatusDict")
    public AfterSaleStatus[] getAfterSaleStatusDict() {
        return AfterSaleStatus.values();
    }

    /**
     * 注入通知类型字典
     */
    @ModelAttribute("notificationTypeDict")
    public NotificationType[] getNotificationTypeDict() {
        return NotificationType.values();
    }

    /**
     * 注入订单状态描述方法
     */
    @ModelAttribute("getOrderStatusDesc")
    public java.util.function.Function<Integer, String> getOrderStatusDesc() {
        return OrderStatus::getDescription;
    }

    /**
     * 注入订单状态样式方法
     */
    @ModelAttribute("getOrderStatusStyle")
    public java.util.function.Function<Integer, String> getOrderStatusStyle() {
        return OrderStatus::getStyle;
    }

    /**
     * 注入商品状态描述方法
     */
    @ModelAttribute("getProductStatusDesc")
    public java.util.function.Function<Integer, String> getProductStatusDesc() {
        return ProductStatus::getDescription;
    }

    /**
     * 注入商品状态样式方法
     */
    @ModelAttribute("getProductStatusStyle")
    public java.util.function.Function<Integer, String> getProductStatusStyle() {
        return ProductStatus::getStyle;
    }

    /**
     * 注入审核状态描述方法
     */
    @ModelAttribute("getAuditStatusDesc")
    public java.util.function.Function<Integer, String> getAuditStatusDesc() {
        return AuditStatus::getDescription;
    }

    /**
     * 注入审核状态样式方法
     */
    @ModelAttribute("getAuditStatusStyle")
    public java.util.function.Function<Integer, String> getAuditStatusStyle() {
        return AuditStatus::getStyle;
    }

    /**
     * 注入审批状态描述方法
     */
    @ModelAttribute("getApprovalStatusDesc")
    public java.util.function.Function<Integer, String> getApprovalStatusDesc() {
        return ApprovalStatus::getDescription;
    }

    /**
     * 注入审批状态样式方法
     */
    @ModelAttribute("getApprovalStatusStyle")
    public java.util.function.Function<Integer, String> getApprovalStatusStyle() {
        return ApprovalStatus::getStyle;
    }
}
