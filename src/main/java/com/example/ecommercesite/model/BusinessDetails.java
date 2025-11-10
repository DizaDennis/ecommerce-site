package com.example.ecommercesite.model;


import jakarta.persistence.Entity;
import lombok.*;

@Data
public class BusinessDetails {


    private String businessName;
    private String businessEmail;
    private String businessAddress;
    private String businessMobile;
    private String logo;
    private String banner;

}
