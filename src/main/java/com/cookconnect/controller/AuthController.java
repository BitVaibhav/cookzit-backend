package com.cookconnect.controller;

import com.cookconnect.dto.AuthDto;
import com.cookconnect.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173") // Allow frontend access
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestBody AuthDto.LoginRequest request) {
        String result = authService.sendOtp(request.getPhoneNumber());
        return ResponseEntity.ok(result);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody AuthDto.VerifyOtpRequest request) {
        return authService.verifyOtp(request.getPhoneNumber(), request.getOtp())
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).body("Invalid OTP"));
    }
}
