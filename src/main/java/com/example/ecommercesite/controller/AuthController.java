package com.example.ecommercesite.controller;

import com.example.ecommercesite.domain.USER_ROLE;
import com.example.ecommercesite.model.User;
import com.example.ecommercesite.model.VerificationCode;
import com.example.ecommercesite.repositories.UserRepository;
import com.example.ecommercesite.request.LoginOtpRequest;
import com.example.ecommercesite.request.LoginRequest;
import com.example.ecommercesite.response.ApiResponse;
import com.example.ecommercesite.response.AuthResponse;
import com.example.ecommercesite.response.SignupRequest;
import com.example.ecommercesite.service.impl.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final AuthService authService;

    //PostMapping to add the data to the DB
    @PostMapping("/signup")
    public ResponseEntity <AuthResponse> createUserHandler(@RequestBody SignupRequest req) throws Exception {

        String jwt = authService.createUser(req);
        AuthResponse res = new AuthResponse();
        res.setJwt(jwt);
        res.setMessage("Registration successful");
        res.setRole(USER_ROLE.ROLE_CUSTOMER);

        return ResponseEntity.ok(res);

    }

    @PostMapping("/send/login-signup-otp")
    public ResponseEntity <ApiResponse> sendOtpHandler(@RequestBody LoginOtpRequest req) throws Exception {

        authService.sendLoginOtp(req.getEmail(),req.getRole());

        ApiResponse res = new ApiResponse();


        res.setMessage("OTP sent successfully");


        return ResponseEntity.ok(res);

    }

    @PostMapping("/signin")
    public ResponseEntity <AuthResponse> loginHandler(@RequestBody LoginRequest req) throws Exception {

        AuthResponse authResponse = authService.signIn(req);


        return ResponseEntity.ok(authResponse);

    }

}
