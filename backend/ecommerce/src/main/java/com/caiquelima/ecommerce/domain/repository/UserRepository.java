package com.caiquelima.ecommerce.domain.repository;

import com.caiquelima.ecommerce.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}