package com.example.ecommercesite.repositories;

import com.example.ecommercesite.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository< Address, Long> {
}
