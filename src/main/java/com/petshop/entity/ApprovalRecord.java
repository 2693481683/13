package com.petshop.entity;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 审批记录实体类
 */
@Entity
@Table(name = "approval_record")
public class ApprovalRecord extends BaseEntity {

    @Column(name = "business_id", nullable = false)
    private Long businessId;

    @Column(name = "business_type", nullable = false)
    private Integer businessType;

    @Column(name = "process_id", nullable = false)
    private Long processId;

    @Column(name = "current_node_id")
    private Long currentNodeId;

    @Column(name = "current_node_name", length = 50)
    private String currentNodeName;

    @Column(name = "approval_status")
    private Integer approvalStatus = 0;

    @Column(name = "applicant_id", nullable = false)
    private Long applicantId;

    @Column(name = "applicant_name", length = 50)
    private String applicantName;

    @Column(name = "apply_time")
    private LocalDateTime applyTime;

    @Column(name = "approval_content", columnDefinition = "TEXT")
    private String approvalContent;

    @Transient
    private ApprovalProcess process;

    @Transient
    private List<ApprovalDetail> approvalDetails;

    // Getters and Setters
    public Long getBusinessId() {
        return businessId;
    }

    public void setBusinessId(Long businessId) {
        this.businessId = businessId;
    }

    public Integer getBusinessType() {
        return businessType;
    }

    public void setBusinessType(Integer businessType) {
        this.businessType = businessType;
    }

    public Long getProcessId() {
        return processId;
    }

    public void setProcessId(Long processId) {
        this.processId = processId;
    }

    public Long getCurrentNodeId() {
        return currentNodeId;
    }

    public void setCurrentNodeId(Long currentNodeId) {
        this.currentNodeId = currentNodeId;
    }

    public String getCurrentNodeName() {
        return currentNodeName;
    }

    public void setCurrentNodeName(String currentNodeName) {
        this.currentNodeName = currentNodeName;
    }

    public Integer getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(Integer approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public Long getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(Long applicantId) {
        this.applicantId = applicantId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public LocalDateTime getApplyTime() {
        return applyTime;
    }

    public void setApplyTime(LocalDateTime applyTime) {
        this.applyTime = applyTime;
    }

    public String getApprovalContent() {
        return approvalContent;
    }

    public void setApprovalContent(String approvalContent) {
        this.approvalContent = approvalContent;
    }

    public ApprovalProcess getProcess() {
        return process;
    }

    public void setProcess(ApprovalProcess process) {
        this.process = process;
    }

    public List<ApprovalDetail> getApprovalDetails() {
        return approvalDetails;
    }

    public void setApprovalDetails(List<ApprovalDetail> approvalDetails) {
        this.approvalDetails = approvalDetails;
    }
}
