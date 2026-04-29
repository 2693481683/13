package com.petshop.controller;

import com.petshop.entity.Inventory;
import com.petshop.entity.InventoryCheck;
import com.petshop.entity.ReplenishSuggestion;
import com.petshop.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * 库存管理控制器
 */
@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(required = false) String productName,
                       @RequestParam(required = false) Boolean isWarning,
                       Model model) {
        Page<Inventory> inventoryPage = inventoryService.findInventory(
                productName, null, isWarning,
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime")));
        
        model.addAttribute("inventoryList", inventoryPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", inventoryPage.getTotalPages());
        model.addAttribute("productName", productName);
        model.addAttribute("isWarning", isWarning);
        
        return "inventory/list";
    }

    @GetMapping("/stock-in")
    public String stockInForm() {
        return "inventory/stock-in";
    }

    @PostMapping("/stock-in")
    public String stockIn(@RequestParam Long productId,
                           @RequestParam Long merchantId,
                           @RequestParam Integer quantity,
                           RedirectAttributes redirectAttributes) {
        try {
            inventoryService.stockIn(productId, merchantId, quantity);
            redirectAttributes.addFlashAttribute("message", "入库成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "入库失败：" + e.getMessage());
        }
        return "redirect:/inventory/list";
    }

    @GetMapping("/check/list")
    public String checkList(Model model) {
        model.addAttribute("warningInventory", inventoryService.findWarningInventory(null));
        return "inventory/check-list";
    }

    @PostMapping("/check/create")
    public String createCheck(@RequestParam Long merchantId,
                               @RequestParam Long checkerId,
                               @RequestParam String checkerName,
                               @RequestParam(defaultValue = "1") Integer checkType,
                               RedirectAttributes redirectAttributes) {
        try {
            InventoryCheck check = inventoryService.createCheck(merchantId, checkerId, checkerName, checkType);
            redirectAttributes.addFlashAttribute("message", "盘点单创建成功，单号：" + check.getCheckNo());
            return "redirect:/inventory/check/detail/" + check.getId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "创建失败：" + e.getMessage());
            return "redirect:/inventory/check/list";
        }
    }

    @GetMapping("/check/detail/{id}")
    public String checkDetail(@PathVariable Long id, Model model) {
        model.addAttribute("checkId", id);
        return "inventory/check-detail";
    }

    @PostMapping("/check/add-detail")
    public String addCheckDetail(@RequestParam Long checkId,
                                  @RequestParam Long productId,
                                  @RequestParam Integer actualQuantity,
                                  @RequestParam(required = false) String checkRemark,
                                  RedirectAttributes redirectAttributes) {
        try {
            inventoryService.addCheckDetail(checkId, productId, actualQuantity, checkRemark);
            redirectAttributes.addFlashAttribute("message", "盘点明细添加成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "添加失败：" + e.getMessage());
        }
        return "redirect:/inventory/check/detail/" + checkId;
    }

    @PostMapping("/check/complete")
    public String completeCheck(@RequestParam Long checkId, RedirectAttributes redirectAttributes) {
        try {
            inventoryService.completeCheck(checkId);
            redirectAttributes.addFlashAttribute("message", "盘点完成，已生成补货建议");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "操作失败：" + e.getMessage());
        }
        return "redirect:/inventory/check/list";
    }

    @GetMapping("/replenish/list")
    public String replenishList(@RequestParam(required = false) Long merchantId,
                                 @RequestParam(required = false) Integer status,
                                 Model model) {
        List<ReplenishSuggestion> suggestions = inventoryService.findReplenishSuggestions(merchantId, status);
        model.addAttribute("suggestions", suggestions);
        model.addAttribute("merchantId", merchantId);
        model.addAttribute("status", status);
        return "inventory/replenish-list";
    }
}
