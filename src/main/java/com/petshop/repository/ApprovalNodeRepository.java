package com.petshop.repository;

import com.petshop.entity.ApprovalNode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 审批流程节点数据访问层
 */
@Repository
public interface ApprovalNodeRepository extends JpaRepository<ApprovalNode, Long> {

    List<ApprovalNode> findByProcessId(Long processId);

    List<ApprovalNode> findByProcessIdOrderByNodeLevel(Long processId);

    Optional<ApprovalNode> findByProcessIdAndNodeLevel(Long processId, Integer nodeLevel);
}
