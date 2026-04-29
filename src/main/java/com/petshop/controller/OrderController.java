package com.petshop.controller;

import com.petshop.constant.OrderStatus;
import com.petshop.context.UserContext;
import com.petshop.entity.Orders;
import com.petshop.exception.NotLoggedInException;
import com.petshop.exception.PermissionDeniedException;
import com.petshop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * 订单管理控制器
 */
@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserContext userContext;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(required = false) String orderNo,
                       @RequestParam(required = false) Integer orderStatus,
                       @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
                       @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime,
                       Model model) {
        
        Long merchantId = userContext.isMerchantAdmin() ? userContext.getCurrentMerchantId() : null;
        
        Page<Orders> orderPage = orderService.findOrders(
                orderNo, merchantId, orderStatus, startTime, endTime,
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime")));
        
        model.addAttribute("orders", orderPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", orderPage.getTotalPages());
        model.addAttribute("orderNo", orderNo);
        model.addAttribute("orderStatus", orderStatus);
        model.addAttribute("startTime", startTime);
        model.addAttribute("endTime", endTime);
        model.addAttribute("orderStatusEnum", OrderStatus.class);
        model.addAttribute("pageTitle", "订单管理");
        model.addAttribute("activeMenu", "order");
        
        return "order/list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<Orders> orderOpt = orderService.findById(id);
        if (!orderOpt.isPresent()) {
            return "redirect:/order/list";
        }
        
        Orders order = orderOpt.get();
        model.addAttribute("order", order);
        model.addAttribute("orderItems", orderService.findOrderItems(id));
        model.addAttribute("orderStatusEnum", OrderStatus.class);
        model.addAttribute("pageTitle", "订单详情");
        model.addAttribute("activeMenu", "order");
        
        return "order/detail";
    }

    @PostMapping("/pay")
    public String pay(@RequestParam Long orderId, RedirectAttributes redirectAttributes) {
        if (!userContext.isLoggedIn()) {
            throw new NotLoggedInException("用户未登录");
        }
        
        try {
            orderService.payOrder(orderId);
            redirectAttributes.addFlashAttribute("message", "支付成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "支付失败：" + e.getMessage());
        }
        return "redirect:/order/detail/" + orderId;
    }

    @GetMapping("/ship/{orderId}")
    public String shipForm(@PathVariable Long orderId, Model model) {
        Optional<Orders> orderOpt = orderService.findById(orderId);
        if (!orderOpt.isPresent()) {
            return "redirect:/order/list";
        }
        
        model.addAttribute("order", orderOpt.get());
        model.addAttribute("pageTitle", "订单发货");
        model.addAttribute("activeMenu", "order");
        return "order/ship-form";
    }

    @PostMapping("/ship")
    public String ship(@RequestParam Long orderId,
                        @RequestParam String logisticsCompany,
                        @RequestParam String logisticsNo,
                        @RequestParam String senderName,
                        @RequestParam String senderPhone,
                        @RequestParam String senderAddress,
                        RedirectAttributes redirectAttributes) {
        
        if (!userContext.isLoggedIn()) {
            throw new NotLoggedInException("用户未登录");
        }
        
        try {
            orderService.shipOrder(orderId, logisticsCompany, logisticsNo, 
                    senderName, senderPhone, senderAddress);
            redirectAttributes.addFlashAttribute("message", "发货成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "发货失败：" + e.getMessage());
        }
        return "redirect:/order/detail/" + orderId;
    }

    @PostMapping("/receive")
    public String receive(@RequestParam Long orderId, RedirectAttributes redirectAttributes) {
        if (!userContext.isLoggedIn()) {
            throw new NotLoggedInException("用户未登录");
        }
        
        try {
            orderService.receiveOrder(orderId);
            redirectAttributes.addFlashAttribute("message", "收货确认成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "操作失败：" + e.getMessage());
        }
        return "redirect:/order/detail/" + orderId;
    }

    @PostMapping("/cancel")
    public String cancel(@RequestParam Long orderId, RedirectAttributes redirectAttributes) {
        if (!userContext.isLoggedIn()) {
            throw new NotLoggedInException("用户未登录");
        }
        
        try {
            orderService.cancelOrder(orderId);
            redirectAttributes.addFlashAttribute("message", "订单已取消");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "取消失败：" + e.getMessage());
        }
        return "redirect:/order/list";
    }
}
