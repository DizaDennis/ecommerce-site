package com.example.ecommercesite.response;

import com.example.ecommercesite.domain.USER_ROLE;
import lombok.Data;

//makes the getter & setter methods available
@Data
public class AuthResponse {

    private String jwt;
    private String message;
    private USER_ROLE role;


}
