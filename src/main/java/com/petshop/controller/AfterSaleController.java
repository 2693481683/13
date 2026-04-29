package com.petshop.controller;

import com.petshop.entity.AfterSale;
import com.petshop.service.AfterSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * 售后管理控制器
 */
@Controller
@RequestMapping("/after-sale")
public class AfterSaleController {

    @Autowired
    private AfterSaleService afterSaleService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(required = false) String afterSaleNo,
                       @RequestParam(required = false) Integer afterSaleType,
                       @RequestParam(required = false) Integer afterSaleStatus,
                       Model model) {
        Page<AfterSale> afterSalePage = afterSaleService.findAfterSales(
                afterSaleNo, null, afterSaleType, afterSaleStatus,
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime")));
        
        model.addAttribute("afterSales", afterSalePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", afterSalePage.getTotalPages());
        model.addAttribute("afterSaleNo", afterSaleNo);
        model.addAttribute("afterSaleType", afterSaleType);
        model.addAttribute("afterSaleStatus", afterSaleStatus);
        
        return "after-sale/list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<AfterSale> afterSaleOpt = afterSaleService.findById(id);
        if (!afterSaleOpt.isPresent()) {
            return "redirect:/after-sale/list";
        }
        
        model.addAttribute("afterSale", afterSaleOpt.get());
        return "after-sale/detail";
    }

    @GetMapping("/apply")
    public String applyForm(Model model) {
        model.addAttribute("afterSale", new AfterSale());
        return "after-sale/apply-form";
    }

    @PostMapping("/apply")
    public String apply(@ModelAttribute AfterSale afterSale, RedirectAttributes redirectAttributes) {
        try {
            AfterSale saved = afterSaleService.applyAfterSale(afterSale);
            redirectAttributes.addFlashAttribute("message", "售后申请已提交，单号：" + saved.getAfterSaleNo());
            return "redirect:/after-sale/detail/" + saved.getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "申请失败：" + e.getMessage());
            return "redirect:/after-sale/apply";
        }
    }

    @PostMapping("/process")
    public String process(@RequestParam Long afterSaleId,
                           @RequestParam Long processUserId,
                           @RequestParam String processUserName,
                           @RequestParam Integer afterSaleStatus,
                           @RequestParam(required = false) String processResult,
                           @RequestParam(required = false) BigDecimal refundAmount,
                           RedirectAttributes redirectAttributes) {
        try {
            afterSaleService.processAfterSale(afterSaleId, processUserId, processUserName, 
                    afterSaleStatus, processResult, refundAmount);
            redirectAttributes.addFlashAttribute("message", "处理成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "处理失败：" + e.getMessage());
        }
        return "redirect:/after-sale/detail/" + afterSaleId;
    }
}
