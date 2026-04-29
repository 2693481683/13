package com.petshop.controller;

import com.petshop.context.UserContext;
import com.petshop.dto.CurrentUserDTO;
import com.petshop.entity.Inventory;
import com.petshop.entity.Notification;
import com.petshop.exception.NotLoggedInException;
import com.petshop.service.InventoryService;
import com.petshop.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * 仪表盘控制器
 */
@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private UserContext userContext;

    @GetMapping
    public String dashboard(Model model) {
        Long currentUserId = userContext.getCurrentUserId();
        if (currentUserId == null) {
            throw new NotLoggedInException("用户未登录");
        }

        List<Inventory> warningInventory = inventoryService.findWarningInventory(
                userContext.isMerchantAdmin() ? userContext.getCurrentMerchantId() : null);
        
        Page<Notification> notifications = notificationService.findNotifications(
                currentUserId, null, 0, 
                PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "createTime")));
        
        model.addAttribute("warningInventory", warningInventory);
        model.addAttribute("notifications", notifications.getContent());
        model.addAttribute("unreadCount", notificationService.countUnread(currentUserId));
        model.addAttribute("pageTitle", "仪表盘");
        model.addAttribute("activeMenu", "dashboard");
        
        return "dashboard";
    }
}
