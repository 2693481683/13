package com.petshop.repository;

import com.petshop.entity.ApprovalDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 审批详细记录数据访问层
 */
@Repository
public interface ApprovalDetailRepository extends JpaRepository<ApprovalDetail, Long> {

    List<ApprovalDetail> findByApprovalId(Long approvalId);

    List<ApprovalDetail> findByApprovalIdOrderByCreateTime(Long approvalId);
}
