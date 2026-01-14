package com.chromat.EApp.repository;

import com.chromat.EApp.entity.Category;
import com.chromat.EApp.entity.Product;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findByCategoryOrderByPriceDesc(Category category, Pageable pageable);
    //find products by keyword
    Page<Product> findByNameLikeIgnoreCase(String keyword, Pageable pageable);
    
}

