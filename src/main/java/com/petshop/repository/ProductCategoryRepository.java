package com.petshop.repository;

import com.petshop.entity.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 商品类别数据访问层
 */
@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {

    List<ProductCategory> findByParentId(Long parentId);

    List<ProductCategory> findByParentIdOrderBySortOrder(Long parentId);

    Optional<ProductCategory> findByCategoryCode(String categoryCode);

    boolean existsByCategoryCode(String categoryCode);
}
