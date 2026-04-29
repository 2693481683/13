package com.petshop.service;

import com.petshop.constant.ApprovalOpinion;
import com.petshop.constant.ApprovalStatus;
import com.petshop.entity.ApprovalDetail;
import com.petshop.entity.ApprovalNode;
import com.petshop.entity.ApprovalProcess;
import com.petshop.entity.ApprovalRecord;
import com.petshop.repository.ApprovalDetailRepository;
import com.petshop.repository.ApprovalNodeRepository;
import com.petshop.repository.ApprovalProcessRepository;
import com.petshop.repository.ApprovalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 审批流程服务类
 */
@Service
public class ApprovalService {

    @Autowired
    private ApprovalProcessRepository approvalProcessRepository;

    @Autowired
    private ApprovalNodeRepository approvalNodeRepository;

    @Autowired
    private ApprovalRecordRepository approvalRecordRepository;

    @Autowired
    private ApprovalDetailRepository approvalDetailRepository;

    // ============ 审批流程配置 ============

    /**
     * 查询所有审批流程
     */
    public List<ApprovalProcess> findAllProcesses() {
        return approvalProcessRepository.findAll();
    }

    /**
     * 根据类型查询审批流程
     */
    public List<ApprovalProcess> findProcessesByType(Integer processType) {
        return approvalProcessRepository.findByProcessType(processType);
    }

    /**
     * 保存审批流程
     */
    @Transactional
    public ApprovalProcess saveProcess(ApprovalProcess process) {
        return approvalProcessRepository.save(process);
    }

    /**
     * 查询审批节点
     */
    public List<ApprovalNode> findNodesByProcessId(Long processId) {
        return approvalNodeRepository.findByProcessIdOrderByNodeLevel(processId);
    }

    /**
     * 保存审批节点
     */
    @Transactional
    public ApprovalNode saveNode(ApprovalNode node) {
        return approvalNodeRepository.save(node);
    }

    // ============ 审批记录管理 ============

    /**
     * 分页查询审批记录
     */
    public Page<ApprovalRecord> findRecords(Integer businessType, Integer approvalStatus,
                                               Long applicantId, Pageable pageable) {
        return approvalRecordRepository.findByConditions(businessType, approvalStatus, applicantId, pageable);
    }

    /**
     * 根据ID查询审批记录
     */
    public Optional<ApprovalRecord> findRecordById(Long id) {
        return approvalRecordRepository.findById(id);
    }

    /**
     * 启动审批流程
     */
    @Transactional
    public ApprovalRecord startApproval(Integer businessType, Long businessId,
                                          Long applicantId, String applicantName, String approvalContent) {
        List<ApprovalProcess> processes = approvalProcessRepository.findByProcessType(businessType);
        if (processes.isEmpty()) {
            throw new RuntimeException("未找到对应审批流程");
        }
        
        ApprovalProcess process = processes.get(0);
        List<ApprovalNode> nodes = approvalNodeRepository.findByProcessIdOrderByNodeLevel(process.getId());
        
        if (nodes.isEmpty()) {
            throw new RuntimeException("审批流程未配置节点");
        }

        ApprovalNode firstNode = nodes.get(0);

        ApprovalRecord record = new ApprovalRecord();
        record.setBusinessId(businessId);
        record.setBusinessType(businessType);
        record.setProcessId(process.getId());
        record.setCurrentNodeId(firstNode.getId());
        record.setCurrentNodeName(firstNode.getNodeName());
        record.setApprovalStatus(ApprovalStatus.PENDING.getCode());
        record.setApplicantId(applicantId);
        record.setApplicantName(applicantName);
        record.setApplyTime(LocalDateTime.now());
        record.setApprovalContent(approvalContent);
        
        return approvalRecordRepository.save(record);
    }

    /**
     * 审批操作
     */
    @Transactional
    public void approve(Long approvalId, Long approverId, String approverName,
                         Integer approvalOpinion, String approvalRemark) {
        Optional<ApprovalRecord> recordOpt = approvalRecordRepository.findById(approvalId);
        if (!recordOpt.isPresent()) {
            throw new RuntimeException("审批记录不存在");
        }
        
        ApprovalRecord record = recordOpt.get();
        if (ApprovalStatus.fromCode(record.getApprovalStatus()).isCompleted()) {
            throw new RuntimeException("该审批已处理");
        }

        List<ApprovalNode> nodes = approvalNodeRepository.findByProcessIdOrderByNodeLevel(record.getProcessId());
        
        ApprovalDetail detail = new ApprovalDetail();
        detail.setApprovalId(approvalId);
        detail.setNodeId(record.getCurrentNodeId());
        detail.setNodeName(record.getCurrentNodeName());
        detail.setApproverId(approverId);
        detail.setApproverName(approverName);
        detail.setApprovalOpinion(approvalOpinion);
        detail.setApprovalRemark(approvalRemark);
        detail.setApprovalTime(LocalDateTime.now());
        approvalDetailRepository.save(detail);

        if (approvalOpinion == ApprovalOpinion.APPROVED.getCode()) {
            int currentLevel = findCurrentNodeLevel(nodes, record.getCurrentNodeId());
            int maxLevel = nodes.size();
            
            if (currentLevel < maxLevel) {
                ApprovalNode nextNode = findNextNode(nodes, currentLevel);
                record.setCurrentNodeId(nextNode.getId());
                record.setCurrentNodeName(nextNode.getNodeName());
                record.setApprovalStatus(ApprovalStatus.IN_PROGRESS.getCode());
            } else {
                record.setApprovalStatus(ApprovalStatus.APPROVED.getCode());
            }
        } else if (approvalOpinion == ApprovalOpinion.REJECTED.getCode()) {
            record.setApprovalStatus(ApprovalStatus.REJECTED.getCode());
        } else if (approvalOpinion == ApprovalOpinion.RETURNED.getCode()) {
            record.setCurrentNodeId(nodes.get(0).getId());
            record.setCurrentNodeName(nodes.get(0).getNodeName());
            record.setApprovalStatus(ApprovalStatus.PENDING.getCode());
        }
        
        approvalRecordRepository.save(record);
    }

    private int findCurrentNodeLevel(List<ApprovalNode> nodes, Long currentNodeId) {
        for (int i = 0; i < nodes.size(); i++) {
            if (nodes.get(i).getId().equals(currentNodeId)) {
                return i + 1;
            }
        }
        return 1;
    }

    private ApprovalNode findNextNode(List<ApprovalNode> nodes, int currentLevel) {
        for (ApprovalNode node : nodes) {
            if (node.getNodeLevel() == currentLevel + 1) {
                return node;
            }
        }
        return null;
    }

    /**
     * 查询审批详情
     */
    public List<ApprovalDetail> findDetailsByApprovalId(Long approvalId) {
        return approvalDetailRepository.findByApprovalIdOrderByCreateTime(approvalId);
    }
}
