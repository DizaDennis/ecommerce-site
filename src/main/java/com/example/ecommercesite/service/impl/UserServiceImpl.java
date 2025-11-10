package com.example.ecommercesite.service.impl;

import com.example.ecommercesite.config.JwtProvider;
import com.example.ecommercesite.model.User;
import com.example.ecommercesite.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;


    @Override
    public User findUserByJwtToken(String jwt) throws Exception {

        //get the email ID from JWT token
        String email = jwtProvider.getEmailFromJwtToken(jwt);

        return this.findUserByEmail(email);
    }

    @Override
    public User findUserByEmail(String email) throws Exception {

        User user = userRepository.findByEmail(email);

        if(user == null){

            throw new Exception("User not found with email:  " + email);

        }
        return user;
    }
}
