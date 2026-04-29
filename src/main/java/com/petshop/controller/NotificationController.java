package com.petshop.controller;

import com.petshop.entity.Notification;
import com.petshop.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 通知提醒控制器
 */
@Controller
@RequestMapping("/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(required = false) Integer notificationType,
                       @RequestParam(required = false) Integer isRead,
                       Model model) {
        Page<Notification> notificationPage = notificationService.findNotifications(
                1L, notificationType, isRead,
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime")));
        
        model.addAttribute("notifications", notificationPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", notificationPage.getTotalPages());
        model.addAttribute("notificationType", notificationType);
        model.addAttribute("isRead", isRead);
        
        return "notification/list";
    }

    @PostMapping("/mark-read")
    public String markRead(@RequestParam Long notificationId, RedirectAttributes redirectAttributes) {
        try {
            notificationService.markAsRead(notificationId);
            redirectAttributes.addFlashAttribute("message", "已标记为已读");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "操作失败：" + e.getMessage());
        }
        return "redirect:/notification/list";
    }

    @PostMapping("/mark-all-read")
    public String markAllRead(@RequestParam Long receiverId, RedirectAttributes redirectAttributes) {
        try {
            notificationService.markAllAsRead(receiverId);
            redirectAttributes.addFlashAttribute("message", "已全部标记为已读");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "操作失败：" + e.getMessage());
        }
        return "redirect:/notification/list";
    }
}
