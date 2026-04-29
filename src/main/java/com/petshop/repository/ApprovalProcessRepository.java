package com.petshop.repository;

import com.petshop.entity.ApprovalProcess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 审批流程配置数据访问层
 */
@Repository
public interface ApprovalProcessRepository extends JpaRepository<ApprovalProcess, Long> {

    Optional<ApprovalProcess> findByProcessCode(String processCode);

    List<ApprovalProcess> findByProcessType(Integer processType);

    List<ApprovalProcess> findByStatus(Integer status);
}
