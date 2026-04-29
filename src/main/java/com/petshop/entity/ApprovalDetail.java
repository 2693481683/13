package com.petshop.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 审批详细记录实体类
 */
@Entity
@Table(name = "approval_detail")
public class ApprovalDetail extends BaseEntity {

    @Column(name = "approval_id", nullable = false)
    private Long approvalId;

    @Column(name = "node_id", nullable = false)
    private Long nodeId;

    @Column(name = "node_name", length = 50)
    private String nodeName;

    @Column(name = "approver_id")
    private Long approverId;

    @Column(name = "approver_name", length = 50)
    private String approverName;

    @Column(name = "approval_opinion")
    private Integer approvalOpinion;

    @Column(name = "approval_remark", columnDefinition = "TEXT")
    private String approvalRemark;

    @Column(name = "approval_time")
    private LocalDateTime approvalTime;

    @Transient
    private ApprovalRecord approvalRecord;

    // Getters and Setters
    public Long getApprovalId() {
        return approvalId;
    }

    public void setApprovalId(Long approvalId) {
        this.approvalId = approvalId;
    }

    public Long getNodeId() {
        return nodeId;
    }

    public void setNodeId(Long nodeId) {
        this.nodeId = nodeId;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public Long getApproverId() {
        return approverId;
    }

    public void setApproverId(Long approverId) {
        this.approverId = approverId;
    }

    public String getApproverName() {
        return approverName;
    }

    public void setApproverName(String approverName) {
        this.approverName = approverName;
    }

    public Integer getApprovalOpinion() {
        return approvalOpinion;
    }

    public void setApprovalOpinion(Integer approvalOpinion) {
        this.approvalOpinion = approvalOpinion;
    }

    public String getApprovalRemark() {
        return approvalRemark;
    }

    public void setApprovalRemark(String approvalRemark) {
        this.approvalRemark = approvalRemark;
    }

    public LocalDateTime getApprovalTime() {
        return approvalTime;
    }

    public void setApprovalTime(LocalDateTime approvalTime) {
        this.approvalTime = approvalTime;
    }

    public ApprovalRecord getApprovalRecord() {
        return approvalRecord;
    }

    public void setApprovalRecord(ApprovalRecord approvalRecord) {
        this.approvalRecord = approvalRecord;
    }
}
