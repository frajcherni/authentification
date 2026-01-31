package com.ferme.msauth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ferme.msauth.dto.ApiResponse;
import com.ferme.msauth.dto.AuthRequest;
import com.ferme.msauth.dto.LoginRequest;
import com.ferme.msauth.dto.UserResponse;
import com.ferme.msauth.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/login")
    public ApiResponse<UserResponse> login(@RequestBody LoginRequest req){
        return service.login(
            req.getUsername(),
            req.getPassword()
        );
    }

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(@RequestBody AuthRequest request){
        return service.register(
                request.getUsername(),
                request.getPassword()
        );
    }


}
