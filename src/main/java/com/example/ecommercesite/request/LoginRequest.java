package com.example.ecommercesite.request;

import lombok.Data;

@Data // makes Getter/Setter methods available
public class LoginRequest {

    private String email;
    private String otp;

}
