package com.petshop.controller;

import com.petshop.entity.Inventory;
import com.petshop.entity.Notification;
import com.petshop.service.InventoryService;
import com.petshop.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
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

    @GetMapping
    public String dashboard(@AuthenticationPrincipal User user, Model model) {
        List<Inventory> warningInventory = inventoryService.findWarningInventory(null);
        Page<Notification> notifications = notificationService.findNotifications(
                1L, null, 0, 
                PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "createTime")));
        
        model.addAttribute("warningInventory", warningInventory);
        model.addAttribute("notifications", notifications.getContent());
        model.addAttribute("unreadCount", notificationService.countUnread(1L));
        model.addAttribute("username", user.getUsername());
        
        return "dashboard";
    }
}
