package com.petshop.service;

import com.petshop.entity.MerchantQuota;
import com.petshop.repository.MerchantQuotaRepository;
import com.petshop.repository.OrdersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 商家额度服务类
 */
@Service
public class MerchantQuotaService {

    @Autowired
    private MerchantQuotaRepository merchantQuotaRepository;

    @Autowired
    private OrdersRepository ordersRepository;

    /**
     * 查询商家额度
     */
    public List<MerchantQuota> findByMerchantId(Long merchantId) {
        return merchantQuotaRepository.findByMerchantId(merchantId);
    }

    /**
     * 保存额度配置
     */
    @Transactional
    public MerchantQuota save(MerchantQuota quota) {
        Optional<MerchantQuota> existingQuota = merchantQuotaRepository
                .findByMerchantIdAndQuotaTypeAndQuotaYearAndQuotaMonth(
                        quota.getMerchantId(), quota.getQuotaType(), quota.getQuotaYear(), quota.getQuotaMonth());
        
        if (existingQuota.isPresent()) {
            MerchantQuota oldQuota = existingQuota.get();
            oldQuota.setTotalQuota(quota.getTotalQuota());
            oldQuota.setWarningThreshold(quota.getWarningThreshold());
            oldQuota.setStatus(quota.getStatus());
            return merchantQuotaRepository.save(oldQuota);
        }
        
        return merchantQuotaRepository.save(quota);
    }

    /**
     * 更新已使用额度
     */
    @Transactional
    public void updateUsedQuota(Long merchantId, BigDecimal amount) {
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();

        updateUsedQuota(merchantId, 1, year, month, amount);
        updateUsedQuota(merchantId, 2, year, month, amount);
    }

    /**
     * 更新指定类型的已使用额度
     */
    private void updateUsedQuota(Long merchantId, Integer quotaType, Integer year, Integer month, BigDecimal amount) {
        List<MerchantQuota> quotas = merchantQuotaRepository.findByMerchantIdAndQuotaTypeAndYearAndMonth(
                merchantId, quotaType, quotaType == 1 ? year : null, quotaType == 2 ? month : null);
        
        for (MerchantQuota quota : quotas) {
            BigDecimal newUsed = quota.getUsedQuota().add(amount);
            quota.setUsedQuota(newUsed);
            merchantQuotaRepository.save(quota);
            
            checkQuotaWarning(quota);
        }
    }

    /**
     * 检查额度预警
     */
    private void checkQuotaWarning(MerchantQuota quota) {
        if (quota.getTotalQuota().compareTo(BigDecimal.ZERO) <= 0) {
            return;
        }

        BigDecimal usedPercentage = quota.getUsedQuota()
                .multiply(new BigDecimal("100"))
                .divide(quota.getTotalQuota(), 2, BigDecimal.ROUND_HALF_UP);

        if (usedPercentage.compareTo(quota.getWarningThreshold()) >= 0) {
            triggerQuotaWarning(quota, usedPercentage);
        }

        if (quota.getUsedQuota().compareTo(quota.getTotalQuota()) >= 0) {
            triggerQuotaExceed(quota);
        }
    }

    /**
     * 触发额度预警
     */
    private void triggerQuotaWarning(MerchantQuota quota, BigDecimal usedPercentage) {
        System.out.println("额度预警: 商家ID=" + quota.getMerchantId() + 
                ", 额度类型=" + quota.getQuotaType() + 
                ", 使用百分比=" + usedPercentage + "%");
    }

    /**
     * 触发额度超限
     */
    private void triggerQuotaExceed(MerchantQuota quota) {
        System.out.println("额度超限: 商家ID=" + quota.getMerchantId() + 
                ", 额度类型=" + quota.getQuotaType() + 
                ", 已使用=" + quota.getUsedQuota() + 
                ", 总额度=" + quota.getTotalQuota());
    }

    /**
     * 检查商家额度是否可用
     */
    public boolean checkQuotaAvailable(Long merchantId, BigDecimal amount) {
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();

        List<MerchantQuota> quotas = merchantQuotaRepository.findByMerchantId(merchantId);
        
        for (MerchantQuota quota : quotas) {
            if (quota.getStatus() != 1) {
                continue;
            }

            boolean isMatch = false;
            if (quota.getQuotaType() == 1) {
                isMatch = quota.getQuotaYear() == null || quota.getQuotaYear() == year;
            } else if (quota.getQuotaType() == 2) {
                isMatch = (quota.getQuotaYear() == null || quota.getQuotaYear() == year) &&
                           (quota.getQuotaMonth() == null || quota.getQuotaMonth() == month);
            }

            if (isMatch) {
                BigDecimal remaining = quota.getTotalQuota().subtract(quota.getUsedQuota());
                if (remaining.compareTo(amount) < 0) {
                    return false;
                }
            }
        }
        
        return true;
    }
}
