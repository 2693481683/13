package com.petshop.controller;

import com.petshop.constant.AuditStatus;
import com.petshop.constant.AuditType;
import com.petshop.constant.ProductStatus;
import com.petshop.context.UserContext;
import com.petshop.entity.Product;
import com.petshop.entity.ProductAudit;
import com.petshop.entity.ProductCategory;
import com.petshop.exception.NotLoggedInException;
import com.petshop.exception.PermissionDeniedException;
import com.petshop.repository.ProductCategoryRepository;
import com.petshop.service.ProductService;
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
 * 商品管理控制器
 */
@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductCategoryRepository productCategoryRepository;

    @Autowired
    private UserContext userContext;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(required = false) String productName,
                       @RequestParam(required = false) Long categoryId,
                       @RequestParam(required = false) Integer status,
                       Model model) {
        
        Long merchantId = userContext.isMerchantAdmin() ? userContext.getCurrentMerchantId() : null;
        
        Page<Product> productPage = productService.findProducts(
                productName, merchantId, categoryId, status,
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime")));
        
        List<ProductCategory> categories = productCategoryRepository.findByParentId(0L);
        
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("categories", categories);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("productName", productName);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("status", status);
        model.addAttribute("pageTitle", "商品管理");
        model.addAttribute("activeMenu", "product");
        
        return "product/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        List<ProductCategory> categories = productCategoryRepository.findByParentId(0L);
        model.addAttribute("categories", categories);
        model.addAttribute("product", new Product());
        model.addAttribute("pageTitle", "新增商品");
        model.addAttribute("activeMenu", "product");
        return "product/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Product> productOpt = productService.findById(id);
        if (!productOpt.isPresent()) {
            return "redirect:/product/list";
        }
        
        List<ProductCategory> categories = productCategoryRepository.findByParentId(0L);
        model.addAttribute("categories", categories);
        model.addAttribute("product", productOpt.get());
        model.addAttribute("pageTitle", "编辑商品");
        model.addAttribute("activeMenu", "product");
        return "product/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        try {
            if (userContext.isMerchantAdmin()) {
                product.setMerchantId(userContext.getCurrentMerchantId());
            }
            productService.save(product);
            redirectAttributes.addFlashAttribute("message", "保存成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "保存失败：" + e.getMessage());
        }
        return "redirect:/product/list";
    }

    @PostMapping("/apply-on-shelf")
    public String applyOnShelf(@RequestParam Long productId,
                                 RedirectAttributes redirectAttributes) {
        Long currentUserId = userContext.getCurrentUserId();
        String currentUserName = userContext.getCurrentUserRealName();
        
        if (currentUserId == null) {
            throw new NotLoggedInException("用户未登录");
        }
        
        try {
            productService.applyOnShelf(productId, currentUserId, currentUserName);
            redirectAttributes.addFlashAttribute("message", "上架申请已提交");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "申请失败：" + e.getMessage());
        }
        return "redirect:/product/list";
    }

    @PostMapping("/apply-off-shelf")
    public String applyOffShelf(@RequestParam Long productId,
                                  RedirectAttributes redirectAttributes) {
        Long currentUserId = userContext.getCurrentUserId();
        String currentUserName = userContext.getCurrentUserRealName();
        
        if (currentUserId == null) {
            throw new NotLoggedInException("用户未登录");
        }
        
        try {
            productService.applyOffShelf(productId, currentUserId, currentUserName);
            redirectAttributes.addFlashAttribute("message", "下架申请已提交");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "申请失败：" + e.getMessage());
        }
        return "redirect:/product/list";
    }

    @GetMapping("/audit/list")
    public String auditList(@RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(required = false) Integer auditType,
                             @RequestParam(required = false) Integer auditStatus,
                             Model model) {
        
        Long merchantId = userContext.isMerchantAdmin() ? userContext.getCurrentMerchantId() : null;
        
        Page<ProductAudit> auditPage = productService.findAudits(
                auditType, auditStatus, merchantId,
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime")));
        
        model.addAttribute("audits", auditPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", auditPage.getTotalPages());
        model.addAttribute("auditType", auditType);
        model.addAttribute("auditStatus", auditStatus);
        model.addAttribute("auditTypeEnum", AuditType.class);
        model.addAttribute("auditStatusEnum", AuditStatus.class);
        model.addAttribute("pageTitle", "商品审核");
        model.addAttribute("activeMenu", "product-audit");
        
        return "product/audit-list";
    }

    @PostMapping("/audit")
    public String audit(@RequestParam Long auditId,
                         @RequestParam Integer auditStatus,
                         @RequestParam(required = false) String auditOpinion,
                         RedirectAttributes redirectAttributes) {
        
        if (!userContext.isAdmin()) {
            throw new PermissionDeniedException("您没有审核权限");
        }
        
        Long currentUserId = userContext.getCurrentUserId();
        String currentUserName = userContext.getCurrentUserRealName();
        
        if (currentUserId == null) {
            throw new NotLoggedInException("用户未登录");
        }
        
        try {
            productService.auditProduct(auditId, currentUserId, currentUserName, auditStatus, auditOpinion);
            redirectAttributes.addFlashAttribute("message", "审核成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "审核失败：" + e.getMessage());
        }
        return "redirect:/product/audit/list";
    }
}
