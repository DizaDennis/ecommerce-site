package com.example.ecommercesite.service.impl;

import com.example.ecommercesite.domain.USER_ROLE;
import com.example.ecommercesite.request.LoginRequest;
import com.example.ecommercesite.response.AuthResponse;
import com.example.ecommercesite.response.SignupRequest;

public interface AuthService {

    String createUser(SignupRequest req) throws Exception;
    void sendLoginOtp(String email, USER_ROLE role) throws Exception;
    AuthResponse signIn(LoginRequest req);




}
