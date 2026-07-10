package com.caiquelima.ecommerce.domain.repository;

import com.caiquelima.ecommerce.domain.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
}