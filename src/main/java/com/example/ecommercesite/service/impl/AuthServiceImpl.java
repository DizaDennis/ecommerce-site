package com.example.ecommercesite.service.impl;

import com.example.ecommercesite.config.JwtProvider;
import com.example.ecommercesite.domain.USER_ROLE;
import com.example.ecommercesite.model.Cart;
import com.example.ecommercesite.model.Seller;
import com.example.ecommercesite.model.User;
import com.example.ecommercesite.model.VerificationCode;
import com.example.ecommercesite.repositories.CartRepository;
import com.example.ecommercesite.repositories.SellerRepository;
import com.example.ecommercesite.repositories.UserRepository;
import com.example.ecommercesite.repositories.VerificationCodeRepository;
import com.example.ecommercesite.request.LoginRequest;
import com.example.ecommercesite.response.AuthResponse;
import com.example.ecommercesite.response.SignupRequest;
import com.example.ecommercesite.utils.OtpUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CartRepository cartRepository;
    private final JwtProvider jwtProvider;
    private final VerificationCodeRepository verificationCodeRepository;
    private final CustomUserServiceImpl customUserService;
    private final EmailService emailService;
    private final SellerRepository sellerRepository;

    @Override
    public String createUser(SignupRequest req) throws Exception {

        //Checking if verification code is in the DB for this email address
        VerificationCode verificationCode = verificationCodeRepository.findByEmail(req.getEmail());

        //Error thrown when it isn't available in the DB
        if(verificationCode == null || !verificationCode.getOtp().equals(req.getOtp()) ) {
            throw new Exception("Incorrect OTP");
        }


        User user = userRepository.findByEmail(req.getEmail());

        if(user ==null){
            User createdUser = new User();
            createdUser.setEmail(req.getEmail());
            createdUser.setFullName(req.getFullName());
            createdUser.setRole(USER_ROLE.ROLE_CUSTOMER);
            createdUser.setMobile("1234532421");
            createdUser.setPassword(passwordEncoder.encode(req.getOtp()));

            user = userRepository.save(createdUser);

            Cart cart = new Cart();
            cart.setUser(user);
            cartRepository.save(cart);

        }

        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority(USER_ROLE.ROLE_CUSTOMER.toString()));

        Authentication authentication = new UsernamePasswordAuthenticationToken(req.getEmail(),null, authorities);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtProvider.generateToken(authentication);
    }

    @Override
    public void sendLoginOtp(String email, USER_ROLE role) throws Exception {
        String SIGNIN_PREFIX = "signin_";


        if(email.startsWith(SIGNIN_PREFIX)) {
            email = email.substring(SIGNIN_PREFIX.length());

            if (role.equals(USER_ROLE.ROLE_SELLER)) {
                Seller seller = sellerRepository.findByEmail(email);
                if (seller == null) {
                    throw new Exception("User not found : " + email);
                }
            }

            else {
                    User user = userRepository.findByEmail(email);
                    if(user == null){
                        throw new Exception("User not found : " + email );
                    }

            }

        }


        VerificationCode existingCode = verificationCodeRepository.findByEmail(email);

        if(existingCode != null){
            verificationCodeRepository.delete(existingCode);
        }
        //Creating new OTP
        String otp = OtpUtil.generateOtp();
        VerificationCode verificationCode = new VerificationCode();
        verificationCode.setOtp(otp);
        verificationCode.setEmail(email);
        //saving to the DB
        verificationCodeRepository.save(verificationCode);

        //Sending the code to the email now that otp is in the db
        String subject = "E-Commerce Signup / Login otp";
        String text = "Your otp is: " + otp;

        emailService.sendVerificationOtpEmail(email,otp,subject,text);
    }

    @Override
    public AuthResponse signIn(LoginRequest req) {

        String username = req.getEmail();
        String otp = req.getOtp();

        Authentication authentication = authenticate(username, otp);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtProvider.generateToken(authentication);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(token);
        authResponse.setMessage("Login Success");

        Collection<? extends  GrantedAuthority> authorities = authentication.getAuthorities();
        String roleName = authorities.isEmpty()?null:authorities.iterator().next().getAuthority();

        authResponse.setRole(USER_ROLE.valueOf(roleName));

        return authResponse;
    }

    //Code to verify OTP
    private Authentication authenticate(String username, String otp) {

        UserDetails userDetails = customUserService.loadUserByUsername(username);
        if(userDetails == null){
            throw new BadCredentialsException("Invalid username or password");
        }
        VerificationCode verificationCode = verificationCodeRepository.findByEmail(username);

        if (verificationCode == null || !verificationCode.getOtp().equals(otp)){
            throw new BadCredentialsException("Invalid OTP");
        }

        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }
}
