package com.caiquelima.ecommerce.domain.repository;

import com.caiquelima.ecommerce.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}