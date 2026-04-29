package com.petshop.entity;

import javax.persistence.*;

/**
 * 审批流程节点实体类
 */
@Entity
@Table(name = "approval_node")
public class ApprovalNode extends BaseEntity {

    @Column(name = "process_id", nullable = false)
    private Long processId;

    @Column(name = "node_name", nullable = false, length = 50)
    private String nodeName;

    @Column(name = "node_level", nullable = false)
    private Integer nodeLevel;

    @Column(name = "approver_role_id")
    private Long approverRoleId;

    @Column(name = "approver_user_id")
    private Long approverUserId;

    @Transient
    private ApprovalProcess process;

    // Getters and Setters
    public Long getProcessId() {
        return processId;
    }

    public void setProcessId(Long processId) {
        this.processId = processId;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public Integer getNodeLevel() {
        return nodeLevel;
    }

    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

    public Long getApproverRoleId() {
        return approverRoleId;
    }

    public void setApproverRoleId(Long approverRoleId) {
        this.approverRoleId = approverRoleId;
    }

    public Long getApproverUserId() {
        return approverUserId;
    }

    public void setApproverUserId(Long approverUserId) {
        this.approverUserId = approverUserId;
    }

    public ApprovalProcess getProcess() {
        return process;
    }

    public void setProcess(ApprovalProcess process) {
        this.process = process;
    }
}
