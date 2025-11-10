package com.example.ecommercesite.model;

import jakarta.persistence.Entity;
import lombok.*;

@Data
public class BankDetails {

    private String accountNumber;
    private String accountHolderName;
    private String ifscCode;


}
