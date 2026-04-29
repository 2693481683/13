package com.petshop.service;

import com.petshop.constant.AfterSaleStatus;
import com.petshop.entity.AfterSale;
import com.petshop.repository.AfterSaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * 售后维权服务类
 */
@Service
public class AfterSaleService {

    @Autowired
    private AfterSaleRepository afterSaleRepository;

    /**
     * 分页查询售后记录
     */
    public Page<AfterSale> findAfterSales(String afterSaleNo, Long merchantId, 
                                            Integer afterSaleType, Integer afterSaleStatus, Pageable pageable) {
        return afterSaleRepository.findByConditions(afterSaleNo, merchantId, afterSaleType, afterSaleStatus, pageable);
    }

    /**
     * 根据ID查询售后
     */
    public Optional<AfterSale> findById(Long id) {
        return afterSaleRepository.findById(id);
    }

    /**
     * 申请售后
     */
    @Transactional
    public AfterSale applyAfterSale(AfterSale afterSale) {
        afterSale.setAfterSaleNo(generateAfterSaleNo());
        afterSale.setAfterSaleStatus(AfterSaleStatus.PENDING.getCode());
        afterSale.setApplyTime(LocalDateTime.now());
        return afterSaleRepository.save(afterSale);
    }

    /**
     * 处理售后
     */
    @Transactional
    public void processAfterSale(Long afterSaleId, Long processUserId, String processUserName,
                                  Integer afterSaleStatus, String processResult, java.math.BigDecimal refundAmount) {
        Optional<AfterSale> afterSaleOpt = afterSaleRepository.findById(afterSaleId);
        if (!afterSaleOpt.isPresent()) {
            throw new RuntimeException("售后记录不存在");
        }
        
        AfterSale afterSale = afterSaleOpt.get();
        if (AfterSaleStatus.fromCode(afterSale.getAfterSaleStatus()).isCompleted()) {
            throw new RuntimeException("该售后已处理");
        }

        afterSale.setProcessUserId(processUserId);
        afterSale.setProcessUserName(processUserName);
        afterSale.setProcessTime(LocalDateTime.now());
        afterSale.setAfterSaleStatus(afterSaleStatus);
        afterSale.setProcessResult(processResult);
        
        if (refundAmount != null) {
            afterSale.setRefundAmount(refundAmount);
        }
        
        afterSaleRepository.save(afterSale);
    }

    /**
     * 生成售后单号
     */
    private String generateAfterSaleNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "AS" + dateStr;
    }
}
