package com.registerloginsystem.registerandlogin.services;

import com.registerloginsystem.registerandlogin.dto.OtpRequest;
import com.registerloginsystem.registerandlogin.dto.Response;
import com.registerloginsystem.registerandlogin.dto.VerifyOtpRequest;

public interface OtpService {
    Response sendOtp(OtpRequest otpRequest);
    Response verifyOtp(VerifyOtpRequest verifyOtpRequest);
}
