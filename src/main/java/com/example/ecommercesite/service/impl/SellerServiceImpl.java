package com.example.ecommercesite.service.impl;


import com.example.ecommercesite.config.JwtProvider;
import com.example.ecommercesite.domain.AccountStatus;
import com.example.ecommercesite.domain.USER_ROLE;
import com.example.ecommercesite.model.Address;
import com.example.ecommercesite.model.Seller;
import com.example.ecommercesite.repositories.AddressRepository;
import com.example.ecommercesite.repositories.SellerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SellerServiceImpl implements SellerService {

    private final SellerRepository sellerRepository;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;
    private final AddressRepository addressRepository;


    @Override
    public Seller getSellerProfile(String jwt) throws Exception {
        String email = jwtProvider.getEmailFromJwtToken(jwt);

        return this.getSellerByEmail(email);
    }

    @Override
    public Seller createSeller(Seller seller) throws Exception {

        //First check to see if the seller is in the DB
        Seller existingSeller = sellerRepository.findByEmail(seller.getEmail());

        if(existingSeller != null ){
            throw new Exception("Email provided is associated with an existing Seller");
        }
        Address savedAddress = addressRepository.save(seller.getPickupAddress()); //Collection Address

        Seller newSeller = new Seller();
        newSeller.setEmail(seller.getEmail());
        newSeller.setPassword(passwordEncoder.encode(seller.getPassword()));
        newSeller.setSellerName(seller.getSellerName());
        newSeller.setPickupAddress(seller.getPickupAddress());
        newSeller.setGSTN(seller.getGSTN());
        newSeller.setRole(USER_ROLE.ROLE_SELLER);
        newSeller.setMobile(seller.getMobile());
        newSeller.setBankDetails(seller.getBankDetails());
        newSeller.setBusinessDetails(newSeller.getBusinessDetails());


        return sellerRepository.save(newSeller);
    }

    @Override
    public Seller getSellerById(Long id) throws Exception {
        return sellerRepository.findById(id).orElseThrow(()-> new Exception("Seller not found using the following id: " + id));
    }

    @Override
    public Seller getSellerByEmail(String email) throws Exception {

        Seller seller = sellerRepository.findByEmail(email);

        if(seller == null){
            throw new Exception("Seller not found with email: " + email);
        }
        return null;
    }

    @Override
    public List<Seller> getAllSellers(AccountStatus accountStatus) {
        return sellerRepository.findByAccountStatus(accountStatus);
    }

    @Override
    public Seller updateSeller(Long id, Seller seller) throws Exception {
        Seller existingSeller = this.getSellerById(id);

        if(seller.getSellerName() != null){
            existingSeller.setSellerName(seller.getSellerName());
        }
        if(seller.getMobile() != null){
            existingSeller.setMobile(seller.getMobile());
        }
        if(seller.getEmail() != null){
            existingSeller.setEmail(seller.getEmail());
        }
        if(seller.getBusinessDetails() != null
                && seller.getBusinessDetails().getBusinessName() != null){

                existingSeller.getBusinessDetails().setBusinessName(seller.getBusinessDetails().getBusinessName());
        }
        if(seller.getBankDetails() != null
                    && seller.getBankDetails().getAccountHolderName() != null
                    && seller.getBankDetails().getIfscCode() != null
                    && seller.getBankDetails().getAccountNumber() != null ){

            existingSeller.getBankDetails().setAccountHolderName((seller.getBankDetails().getAccountHolderName()));
            existingSeller.getBankDetails().setIfscCode((seller.getBankDetails().getIfscCode()));
            existingSeller.getBankDetails().setAccountNumber((seller.getBankDetails().getAccountNumber()));
            }

        if(seller.getPickupAddress() != null
        && seller.getPickupAddress().getStreetAddress() != null
        && seller.getPickupAddress().getMobile() != null
        && seller.getPickupAddress().getCity() != null
        && seller.getPickupAddress().getProvince() != null){
            existingSeller.getPickupAddress().setStreetAddress(seller.getPickupAddress().getStreetAddress());
            existingSeller.getPickupAddress().setMobile(seller.getPickupAddress().getMobile());
            existingSeller.getPickupAddress().setCity(seller.getPickupAddress().getCity());
            existingSeller.getPickupAddress().setProvince(seller.getPickupAddress().getProvince());
        }

        if(seller.getGSTN() != null){
            existingSeller.setGSTN(seller.getGSTN());
        }



        return sellerRepository.save(existingSeller);
    }

    @Override
    public void deleteSeller(Long id) throws Exception {
        Seller seller = getSellerById(id);
        sellerRepository.delete(seller);
    }

    @Override
    public Seller verifyEmail(String email, String otp) throws Exception {
        Seller seller = getSellerByEmail(email);
        seller.setEmailVefified(true);//check seller entity

        return sellerRepository.save(seller);
    }

    @Override
    public Seller updateSellerAccountStatus(Long sellerId, AccountStatus accountStatus) throws Exception {

        Seller seller = getSellerById(sellerId);
        seller.setAccountStatus(accountStatus);
        return sellerRepository.save(seller);
    }
}
