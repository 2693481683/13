package com.petshop.service;

import com.petshop.constant.InventoryCheckStatus;
import com.petshop.constant.InventoryDifferenceType;
import com.petshop.entity.Inventory;
import com.petshop.entity.InventoryCheck;
import com.petshop.entity.InventoryCheckDetail;
import com.petshop.entity.Product;
import com.petshop.entity.ReplenishSuggestion;
import com.petshop.repository.InventoryCheckDetailRepository;
import com.petshop.repository.InventoryCheckRepository;
import com.petshop.repository.InventoryRepository;
import com.petshop.repository.ProductRepository;
import com.petshop.repository.ReplenishSuggestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

/**
 * 库存服务类
 */
@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private InventoryCheckRepository inventoryCheckRepository;

    @Autowired
    private InventoryCheckDetailRepository inventoryCheckDetailRepository;

    @Autowired
    private ReplenishSuggestionRepository replenishSuggestionRepository;

    @Autowired
    private ProductRepository productRepository;

    /**
     * 分页查询库存
     */
    public Page<Inventory> findInventory(String productName, Long merchantId, Boolean isWarning, Pageable pageable) {
        return inventoryRepository.findByConditions(productName, merchantId, isWarning, pageable);
    }

    /**
     * 查询预警库存
     */
    public List<Inventory> findWarningInventory(Long merchantId) {
        if (merchantId == null) {
            return inventoryRepository.findWarningInventory();
        }
        return inventoryRepository.findWarningInventoryByMerchantId(merchantId);
    }

    /**
     * 根据产品ID和商家ID查询库存
     */
    public Optional<Inventory> findByProductIdAndMerchantId(Long productId, Long merchantId) {
        return inventoryRepository.findByProductIdAndMerchantId(productId, merchantId);
    }

    /**
     * 保存库存
     */
    @Transactional
    public Inventory save(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    /**
     * 入库
     */
    @Transactional
    public void stockIn(Long productId, Long merchantId, Integer quantity) {
        Optional<Inventory> inventoryOpt = inventoryRepository.findByProductIdAndMerchantId(productId, merchantId);
        Inventory inventory;
        if (inventoryOpt.isPresent()) {
            inventory = inventoryOpt.get();
            inventory.setStockQuantity(inventory.getStockQuantity() + quantity);
            inventory.setLastInTime(LocalDateTime.now());
        } else {
            inventory = new Inventory();
            inventory.setProductId(productId);
            inventory.setMerchantId(merchantId);
            inventory.setStockQuantity(quantity);
            inventory.setLastInTime(LocalDateTime.now());
        }
        inventoryRepository.save(inventory);
    }

    /**
     * 出库
     */
    @Transactional
    public void stockOut(Long productId, Long merchantId, Integer quantity) {
        Optional<Inventory> inventoryOpt = inventoryRepository.findByProductIdAndMerchantId(productId, merchantId);
        if (!inventoryOpt.isPresent()) {
            throw new RuntimeException("库存不存在");
        }
        Inventory inventory = inventoryOpt.get();
        if (inventory.getStockQuantity() < quantity) {
            throw new RuntimeException("库存不足");
        }
        inventory.setStockQuantity(inventory.getStockQuantity() - quantity);
        inventory.setLastOutTime(LocalDateTime.now());
        inventoryRepository.save(inventory);
    }

    /**
     * 创建盘点单
     */
    @Transactional
    public InventoryCheck createCheck(Long merchantId, Long checkerId, String checkerName, Integer checkType) {
        InventoryCheck check = new InventoryCheck();
        check.setCheckNo(generateCheckNo());
        check.setMerchantId(merchantId);
        check.setCheckType(checkType);
        check.setCheckStatus(InventoryCheckStatus.IN_PROGRESS.getCode());
        check.setCheckerId(checkerId);
        check.setCheckerName(checkerName);
        check.setCheckTime(LocalDateTime.now());
        
        return inventoryCheckRepository.save(check);
    }

    /**
     * 添加盘点明细
     */
    @Transactional
    public InventoryCheckDetail addCheckDetail(Long checkId, Long productId, Integer actualQuantity, String checkRemark) {
        Optional<InventoryCheck> checkOpt = inventoryCheckRepository.findById(checkId);
        if (!checkOpt.isPresent()) {
            throw new RuntimeException("盘点单不存在");
        }
        
        Optional<Inventory> inventoryOpt = inventoryRepository.findByProductIdAndMerchantId(
            productId, checkOpt.get().getMerchantId());
        if (!inventoryOpt.isPresent()) {
            throw new RuntimeException("该商品库存不存在");
        }

        Inventory inventory = inventoryOpt.get();
        InventoryCheckDetail detail = new InventoryCheckDetail();
        detail.setCheckId(checkId);
        detail.setProductId(productId);
        
        Optional<Product> productOpt = productRepository.findById(productId);
        productOpt.ifPresent(product -> detail.setProductName(product.getProductName()));
        
        detail.setBookQuantity(inventory.getStockQuantity());
        detail.setActualQuantity(actualQuantity);
        detail.setDifferenceQuantity(actualQuantity - inventory.getStockQuantity());
        
        if (actualQuantity > inventory.getStockQuantity()) {
            detail.setDifferenceType(InventoryDifferenceType.OVER.getCode());
        } else if (actualQuantity < inventory.getStockQuantity()) {
            detail.setDifferenceType(InventoryDifferenceType.SHORT.getCode());
        } else {
            detail.setDifferenceType(InventoryDifferenceType.NORMAL.getCode());
        }
        
        detail.setCheckRemark(checkRemark);
        
        return inventoryCheckDetailRepository.save(detail);
    }

    /**
     * 完成盘点
     */
    @Transactional
    public void completeCheck(Long checkId) {
        Optional<InventoryCheck> checkOpt = inventoryCheckRepository.findById(checkId);
        if (!checkOpt.isPresent()) {
            throw new RuntimeException("盘点单不存在");
        }
        
        InventoryCheck check = checkOpt.get();
        List<InventoryCheckDetail> details = inventoryCheckDetailRepository.findByCheckId(checkId);
        
        int totalCount = details.size();
        int diffCount = (int) details.stream()
                .filter(d -> d.getDifferenceType() != InventoryDifferenceType.NORMAL.getCode())
                .count();
        
        check.setTotalProductCount(totalCount);
        check.setDifferenceCount(diffCount);
        check.setCheckStatus(InventoryCheckStatus.COMPLETED.getCode());
        
        inventoryCheckRepository.save(check);
        
        generateReplenishSuggestions(check);
    }

    /**
     * 生成补货建议
     */
    private void generateReplenishSuggestions(InventoryCheck check) {
        List<InventoryCheckDetail> details = inventoryCheckDetailRepository.findByCheckIdAndDifferenceTypeIsNotNull(check.getId());
        
        for (InventoryCheckDetail detail : details) {
            if (detail.getDifferenceType() == InventoryDifferenceType.SHORT.getCode()) {
                Optional<Inventory> inventoryOpt = inventoryRepository.findByProductIdAndMerchantId(
                    detail.getProductId(), check.getMerchantId());
                
                if (inventoryOpt.isPresent()) {
                    Inventory inventory = inventoryOpt.get();
                    if (detail.getActualQuantity() <= inventory.getMinStockWarning()) {
                        ReplenishSuggestion suggestion = new ReplenishSuggestion();
                        suggestion.setProductId(detail.getProductId());
                        suggestion.setMerchantId(check.getMerchantId());
                        suggestion.setCurrentStock(detail.getActualQuantity());
                        suggestion.setMinStockWarning(inventory.getMinStockWarning());
                        suggestion.setSuggestQuantity(inventory.getMinStockWarning() - detail.getActualQuantity() + 20);
                        suggestion.setSuggestReason("盘点发现库存不足，建议补货");
                        suggestion.setStatus(com.petshop.constant.CommonConstants.STATUS_DISABLED);
                        
                        replenishSuggestionRepository.save(suggestion);
                    }
                }
            }
        }
    }

    /**
     * 生成盘点单号
     */
    private String generateCheckNo() {
        String dateStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "CK" + dateStr;
    }

    /**
     * 查询补货建议
     */
    public List<ReplenishSuggestion> findReplenishSuggestions(Long merchantId, Integer status) {
        if (merchantId != null && status != null) {
            return replenishSuggestionRepository.findByMerchantIdAndStatus(merchantId, status);
        } else if (merchantId != null) {
            return replenishSuggestionRepository.findByMerchantId(merchantId);
        } else if (status != null) {
            return replenishSuggestionRepository.findByStatus(status);
        }
        return replenishSuggestionRepository.findAll();
    }
}
