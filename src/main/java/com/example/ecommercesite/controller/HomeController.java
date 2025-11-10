package com.example.ecommercesite.controller;


import com.example.ecommercesite.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {


    @GetMapping
    public ApiResponse HomeControllerHandler(){

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("what kind");
        return apiResponse;
    }


}
