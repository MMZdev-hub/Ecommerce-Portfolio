package com.caiquelima.ecommerce.domain.repository;

import com.caiquelima.ecommerce.domain.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
    
}