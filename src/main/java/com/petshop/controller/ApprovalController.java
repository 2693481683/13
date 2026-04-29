package com.petshop.controller;

import com.petshop.entity.ApprovalRecord;
import com.petshop.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

/**
 * 审批管理控制器
 */
@Controller
@RequestMapping("/approval")
public class ApprovalController {

    @Autowired
    private ApprovalService approvalService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(required = false) Integer businessType,
                       @RequestParam(required = false) Integer approvalStatus,
                       Model model) {
        Page<ApprovalRecord> recordPage = approvalService.findRecords(
                businessType, approvalStatus, null,
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createTime")));
        
        model.addAttribute("records", recordPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", recordPage.getTotalPages());
        model.addAttribute("businessType", businessType);
        model.addAttribute("approvalStatus", approvalStatus);
        
        return "approval/list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<ApprovalRecord> recordOpt = approvalService.findRecordById(id);
        if (!recordOpt.isPresent()) {
            return "redirect:/approval/list";
        }
        
        model.addAttribute("record", recordOpt.get());
        model.addAttribute("details", approvalService.findDetailsByApprovalId(id));
        
        return "approval/detail";
    }

    @PostMapping("/approve")
    public String approve(@RequestParam Long approvalId,
                           @RequestParam Long approverId,
                           @RequestParam String approverName,
                           @RequestParam Integer approvalOpinion,
                           @RequestParam(required = false) String approvalRemark,
                           RedirectAttributes redirectAttributes) {
        try {
            approvalService.approve(approvalId, approverId, approverName, approvalOpinion, approvalRemark);
            redirectAttributes.addFlashAttribute("message", "审批成功");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "审批失败：" + e.getMessage());
        }
        return "redirect:/approval/detail/" + approvalId;
    }
}
