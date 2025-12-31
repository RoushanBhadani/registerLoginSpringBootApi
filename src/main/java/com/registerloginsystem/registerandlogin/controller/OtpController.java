package com.registerloginsystem.registerandlogin.controller;

import com.registerloginsystem.registerandlogin.dto.OtpRequest;
import com.registerloginsystem.registerandlogin.dto.Response;
import com.registerloginsystem.registerandlogin.dto.VerifyOtpRequest;
import com.registerloginsystem.registerandlogin.services.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/otp")
@RequiredArgsConstructor
public class OtpController {
    private final OtpService otpService;

    @PostMapping("/send-otp")
    public ResponseEntity<Response> sendOtp(@RequestBody OtpRequest otpRequest){
        return ResponseEntity.ok(otpService.sendOtp(otpRequest));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Response> verifyOtp(@RequestBody VerifyOtpRequest verifyOtpRequest){
        return ResponseEntity.ok(otpService.verifyOtp(verifyOtpRequest));
    }
}
