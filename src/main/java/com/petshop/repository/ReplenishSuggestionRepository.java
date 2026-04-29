package com.petshop.repository;

import com.petshop.entity.ReplenishSuggestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 补货建议数据访问层
 */
@Repository
public interface ReplenishSuggestionRepository extends JpaRepository<ReplenishSuggestion, Long> {

    List<ReplenishSuggestion> findByMerchantId(Long merchantId);

    List<ReplenishSuggestion> findByStatus(Integer status);

    Optional<ReplenishSuggestion> findByProductIdAndStatus(Long productId, Integer status);

    List<ReplenishSuggestion> findByMerchantIdAndStatus(Long merchantId, Integer status);
}
