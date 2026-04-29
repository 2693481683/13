package com.petshop.controller;

import com.petshop.entity.Merchant;
import com.petshop.entity.MerchantQuota;
import com.petshop.repository.MerchantRepository;
import com.petshop.service.MerchantQuotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * 商家额度管理控制器
 */
@Controller
@RequestMapping("/merchant-quota")
public class MerchantQuotaController {

    @Autowired
    private MerchantQuotaService merchantQuotaService;

    @Autowired
    private MerchantRepository merchantRepository;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) Long merchantId, Model model) {
        List<MerchantQuota> quotas;
        if (merchantId != null) {
            quotas = merchantQuotaService.findByMerchantId(merchantId);
        } else {
            quotas = merchantQuotaService.findByMerchantId(1L);
        }
        
        List<Merchant> merchants = merchantRepository.findAll();
        
        model.addAttribute("quotas", quotas);
        model.addAttribute("merchants", merchants);
        model.addAttribute("merchantId", merchantId);
        
        return "merchant-quota/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        List<Merchant> merchants = merchantRepository.findAll();
        model.addAttribute("merchants", merchants);
        model.addAttribute("quota", new MerchantQuota());
        return "merchant-quota/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        List<Merchant> merchants = merchantRepository.findAll();
        model.addAttribute("merchants", merchants);
        return "merchant-quota/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute MerchantQuota quota, RedirectAttributes redirectAttributes) {
        try {
            merchantQuotaService.save(quota);
            redirectAttributes.addFlashAttribute("message", "保存成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "保存失败：" + e.getMessage());
        }
        return "redirect:/merchant-quota/list?merchantId=" + quota.getMerchantId();
    }
}
