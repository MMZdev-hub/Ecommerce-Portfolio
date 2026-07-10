package com.caiquelima.ecommerce.domain.repository;

import com.caiquelima.ecommerce.domain.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    
}