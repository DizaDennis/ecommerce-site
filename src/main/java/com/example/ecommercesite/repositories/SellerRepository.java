package com.example.ecommercesite.repositories;

import com.example.ecommercesite.domain.AccountStatus;
import com.example.ecommercesite.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SellerRepository extends JpaRepository<Seller, Long> {

    Seller findByEmail(String email);
    List<Seller> findByAccountStatus(AccountStatus accountStatus); //Field needs to be present in the Seller entity in order for it to work

}
