package com.petshop.repository;

import com.petshop.entity.ApprovalRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 审批记录数据访问层
 */
@Repository
public interface ApprovalRecordRepository extends JpaRepository<ApprovalRecord, Long> {

    List<ApprovalRecord> findByBusinessIdAndBusinessType(Long businessId, Integer businessType);

    List<ApprovalRecord> findByApplicantId(Long applicantId);

    List<ApprovalRecord> findByApprovalStatus(Integer approvalStatus);

    Page<ApprovalRecord> findByApplicantId(Long applicantId, Pageable pageable);

    Page<ApprovalRecord> findByApprovalStatus(Integer approvalStatus, Pageable pageable);

    @Query("SELECT a FROM ApprovalRecord a WHERE (:businessType IS NULL OR a.businessType = :businessType) " +
           "AND (:approvalStatus IS NULL OR a.approvalStatus = :approvalStatus) " +
           "AND (:applicantId IS NULL OR a.applicantId = :applicantId)")
    Page<ApprovalRecord> findByConditions(
            @Param("businessType") Integer businessType,
            @Param("approvalStatus") Integer approvalStatus,
            @Param("applicantId") Long applicantId,
            Pageable pageable);
}
