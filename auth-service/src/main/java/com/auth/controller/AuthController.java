package com.auth.controller;

import com.auth.dto.RegistrationRequestDTO;
import com.auth.dto.LoginRequestDTO;
import com.auth.dto.UserResponseDTO;
import com.auth.dto.VerifyRequestDTO;
import com.auth.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // Registration endpoint
    @PostMapping("/register")
    public UserResponseDTO register(@Valid @RequestBody RegistrationRequestDTO request) {
        return authService.registerUser(request);
    }

    // Login endpoint (OTP generation)
    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO request) {
        return authService.generateOTP(request.getEmailOrMobile());
    }

    @PostMapping("/verify")
    public String verifyOTP(@RequestParam("emailOrMobile") String emailOrMobile, @RequestBody VerifyRequestDTO request) {
        return authService.verifyOTP(emailOrMobile, request.getOtp());
    }

}
