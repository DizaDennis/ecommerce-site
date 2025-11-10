package com.example.ecommercesite.service.impl;

import com.example.ecommercesite.model.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    User findUserByJwtToken(String jwt) throws Exception;
    User findUserByEmail(String email) throws Exception;

}
