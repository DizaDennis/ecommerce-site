package com.example.ecommercesite.controller;


import com.example.ecommercesite.model.VerificationCode;
import com.example.ecommercesite.repositories.VerificationCodeRepository;
import com.example.ecommercesite.request.LoginRequest;
import com.example.ecommercesite.response.ApiResponse;
import com.example.ecommercesite.response.AuthResponse;
import com.example.ecommercesite.service.impl.AuthService;
import com.example.ecommercesite.service.impl.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sellers")
public class SellerController {

    private final SellerService sellerService;
    private final VerificationCodeRepository verificationCodeRepository;
    private final AuthService authService;

    /*
    @PostMapping("/send/login-otp")
    public ResponseEntity <ApiResponse> sendOtpHandler(@RequestBody VerificationCode req) throws Exception {

        authService.sendLoginOtp(req.getEmail());

        ApiResponse res = new ApiResponse();


        res.setMessage("OTP sent successfully");


        return ResponseEntity.ok(res);

    }

     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginSeller(
            @RequestBody LoginRequest req) throws Exception {
        String otp = req.getOtp();
        String email = req.getEmail();

        /*
        VerificationCode verificationCode = verificationCodeRepository.findByEmail(email);
        //Checking if otp isn't in the db || or the otp provided doesn't match
        if(verificationCode == null || !verificationCode.getOtp().equals(req.getOtp())){
            throw new Exception("Incorrect OTP");
        }

         */

        req.setEmail("Seller_ " + email);
        AuthResponse authResponse = authService.signIn(req);

        return ResponseEntity.ok(authResponse);
    }





}
