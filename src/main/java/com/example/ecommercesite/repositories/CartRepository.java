package com.example.ecommercesite.repositories;

import com.example.ecommercesite.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {



}
