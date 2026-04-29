package com.petshop.entity;

import javax.persistence.*;

/**
 * 审批流程配置实体类
 */
@Entity
@Table(name = "approval_process")
public class ApprovalProcess extends BaseEntity {

    @Column(name = "process_name", nullable = false, length = 100)
    private String processName;

    @Column(name = "process_code", unique = true, nullable = false, length = 50)
    private String processCode;

    @Column(name = "process_type", nullable = false)
    private Integer processType;

    @Column(name = "approval_levels")
    private Integer approvalLevels = 1;

    @Column(name = "status")
    private Integer status = 1;

    // Getters and Setters
    public String getProcessName() {
        return processName;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public String getProcessCode() {
        return processCode;
    }

    public void setProcessCode(String processCode) {
        this.processCode = processCode;
    }

    public Integer getProcessType() {
        return processType;
    }

    public void setProcessType(Integer processType) {
        this.processType = processType;
    }

    public Integer getApprovalLevels() {
        return approvalLevels;
    }

    public void setApprovalLevels(Integer approvalLevels) {
        this.approvalLevels = approvalLevels;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
