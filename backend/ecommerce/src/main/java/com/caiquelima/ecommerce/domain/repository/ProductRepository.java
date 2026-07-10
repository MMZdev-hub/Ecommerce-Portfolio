package com.caiquelima.ecommerce.domain.repository;

import com.caiquelima.ecommerce.domain.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
}