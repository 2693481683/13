package com.petshop.service;

import com.petshop.constant.AuditStatus;
import com.petshop.constant.AuditType;
import com.petshop.constant.ProductStatus;
import com.petshop.entity.Product;
import com.petshop.entity.ProductAudit;
import com.petshop.repository.ProductAuditRepository;
import com.petshop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * 商品服务类
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductAuditRepository productAuditRepository;

    /**
     * 分页查询商品
     */
    public Page<Product> findProducts(String productName, Long merchantId, Long categoryId, Integer status, Pageable pageable) {
        return productRepository.findByConditions(productName, merchantId, categoryId, status, pageable);
    }

    /**
     * 根据ID查询商品
     */
    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * 保存商品
     */
    @Transactional
    public Product save(Product product) {
        return productRepository.save(product);
    }

    /**
     * 申请上架商品
     */
    @Transactional
    public ProductAudit applyOnShelf(Long productId, Long applicantId, String applicantName) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if (!productOpt.isPresent()) {
            throw new RuntimeException("商品不存在");
        }
        
        Product product = productOpt.get();
        if (product.getStatus() == ProductStatus.ON_SHELF.getCode()) {
            throw new RuntimeException("商品已上架");
        }

        ProductAudit audit = new ProductAudit();
        audit.setProductId(productId);
        audit.setMerchantId(product.getMerchantId());
        audit.setAuditType(AuditType.PRODUCT_ON_SHELF.getCode());
        audit.setAuditStatus(AuditStatus.PENDING.getCode());
        audit.setApplicantId(applicantId);
        audit.setApplicantName(applicantName);
        audit.setApplyTime(LocalDateTime.now());
        
        return productAuditRepository.save(audit);
    }

    /**
     * 申请下架商品
     */
    @Transactional
    public ProductAudit applyOffShelf(Long productId, Long applicantId, String applicantName) {
        Optional<Product> productOpt = productRepository.findById(productId);
        if (!productOpt.isPresent()) {
            throw new RuntimeException("商品不存在");
        }
        
        Product product = productOpt.get();
        if (product.getStatus() != ProductStatus.ON_SHELF.getCode()) {
            throw new RuntimeException("商品未上架，无需下架");
        }

        ProductAudit audit = new ProductAudit();
        audit.setProductId(productId);
        audit.setMerchantId(product.getMerchantId());
        audit.setAuditType(AuditType.PRODUCT_OFF_SHELF.getCode());
        audit.setAuditStatus(AuditStatus.PENDING.getCode());
        audit.setApplicantId(applicantId);
        audit.setApplicantName(applicantName);
        audit.setApplyTime(LocalDateTime.now());
        
        return productAuditRepository.save(audit);
    }

    /**
     * 审核商品
     */
    @Transactional
    public void auditProduct(Long auditId, Long auditorId, String auditorName, Integer auditStatus, String auditOpinion) {
        Optional<ProductAudit> auditOpt = productAuditRepository.findById(auditId);
        if (!auditOpt.isPresent()) {
            throw new RuntimeException("审核记录不存在");
        }
        
        ProductAudit audit = auditOpt.get();
        if (audit.getAuditStatus() != AuditStatus.PENDING.getCode()) {
            throw new RuntimeException("该审核已处理");
        }

        audit.setAuditorId(auditorId);
        audit.setAuditorName(auditorName);
        audit.setAuditTime(LocalDateTime.now());
        audit.setAuditStatus(auditStatus);
        audit.setAuditOpinion(auditOpinion);
        
        productAuditRepository.save(audit);

        if (auditStatus == AuditStatus.APPROVED.getCode()) {
            Optional<Product> productOpt = productRepository.findById(audit.getProductId());
            if (productOpt.isPresent()) {
                Product product = productOpt.get();
                if (audit.getAuditType() == AuditType.PRODUCT_ON_SHELF.getCode()) {
                    product.setStatus(ProductStatus.ON_SHELF.getCode());
                    product.setShelfTime(LocalDateTime.now());
                } else if (audit.getAuditType() == AuditType.PRODUCT_OFF_SHELF.getCode()) {
                    product.setStatus(ProductStatus.OFF_SHELF.getCode());
                    product.setOffShelfTime(LocalDateTime.now());
                }
                productRepository.save(product);
            }
        }
    }

    /**
     * 查询审核记录
     */
    public Page<ProductAudit> findAudits(Integer auditType, Integer auditStatus, Long merchantId, Pageable pageable) {
        return productAuditRepository.findByConditions(auditType, auditStatus, merchantId, pageable);
    }
}
