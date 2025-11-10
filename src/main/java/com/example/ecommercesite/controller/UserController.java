package com.example.ecommercesite.controller;


import com.example.ecommercesite.domain.USER_ROLE;
import com.example.ecommercesite.model.User;
import com.example.ecommercesite.response.AuthResponse;
import com.example.ecommercesite.response.SignupRequest;
import com.example.ecommercesite.service.impl.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users/profile")
    public ResponseEntity<User> createUserHandler(@RequestHeader("Authorization")String jwt) throws Exception {

        User user = userService.findUserByJwtToken(jwt);

        return ResponseEntity.ok(user);

    }



}
