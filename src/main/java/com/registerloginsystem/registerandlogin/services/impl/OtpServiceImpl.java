package com.registerloginsystem.registerandlogin.services.impl;

import com.registerloginsystem.registerandlogin.dto.NotificationDto;
import com.registerloginsystem.registerandlogin.dto.OtpRequest;
import com.registerloginsystem.registerandlogin.dto.Response;
import com.registerloginsystem.registerandlogin.dto.VerifyOtpRequest;
import com.registerloginsystem.registerandlogin.entities.Otp;
import com.registerloginsystem.registerandlogin.entities.User;
import com.registerloginsystem.registerandlogin.exception.NotFoundException;
import com.registerloginsystem.registerandlogin.exception.UserAlreadyExistException;
import com.registerloginsystem.registerandlogin.repositories.OtpRepository;
import com.registerloginsystem.registerandlogin.repositories.UserRepository;
import com.registerloginsystem.registerandlogin.services.NotificationService;
import com.registerloginsystem.registerandlogin.services.OtpService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@Slf4j
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final OtpRepository otpRepository;
    private final NotificationService notificationService;
    private final UserRepository userRepository;

    @Override
    public Response sendOtp(OtpRequest otpRequest) {

        if(userRepository.findByEmail(otpRequest.getEmail()).isPresent()){
            throw new UserAlreadyExistException("User already verified!");
        }

        Optional<Otp> existingOtp = otpRepository.findByEmail(otpRequest.getEmail());

        if(existingOtp.isPresent() && existingOtp.get().getVerified()){
            throw new UserAlreadyExistException("User already verified!");
        }

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);



        Otp otpEntity;
        if (existingOtp.isPresent()) {
            otpEntity = existingOtp.get();
            otpEntity.setOtp(otp);
            otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));
            otpEntity.setVerified(false);
        } else {
            otpEntity = Otp.builder()
                    .email(otpRequest.getEmail())
                    .otp(otp)
                    .expiryTime(LocalDateTime.now().plusMinutes(5))
                    .verified(false)
                    .build();
        }

        otpRepository.save(otpEntity);

        String emailBody =
                "<div style='font-family:Arial,sans-serif;background:#f4f6f8;padding:20px'>" +
                        "<div style='max-width:600px;margin:auto;background:#ffffff;padding:30px;border-radius:8px'>" +

                        "<div style='text-align:center;margin-bottom:20px'>" +
                        "<img src='https://roushan-porfolio.vercel.app/assets/images/roushan-logo.png' " +
                        "alt='Roushan Portfolio Logo' style='max-width:160px' />" +
                        "</div>" +

                        "<h2 style='color:#333'>Email Verification</h2>" +

                        "<p>Dear User,</p>" +

                        "<p>Use the following One-Time Password (OTP) to verify your email address:</p>" +

                        "<div style='font-size:28px;font-weight:bold;color:#4F46E5;" +
                        "text-align:center;margin:20px 0'>" +
                        otp +
                        "</div>" +

                        "<p>This OTP is valid for <b>5 minutes</b>. Please do not share it with anyone.</p>" +

                        "<p>If you did not request this OTP, please ignore this email.</p>" +

                        "<p style='margin-top:30px'>Regards,<br/><b>Roushan Portfolio Team</b></p>" +

                        "</div>" +
                        "</div>";

        NotificationDto notificationDto = NotificationDto.builder()
                .recipient(otpRequest.getEmail())
                .subject("Your One-Time Password (OTP) – Roushan Portfolio")
                .body(emailBody)
                .build();

        notificationService.sendEmail(notificationDto);

        return Response.builder()
                .status(200)
                .message("OTP Send successfully").build();
    }

    @Override
    public Response verifyOtp(VerifyOtpRequest verifyOtpRequest) {
        Otp savedOtpUser = otpRepository.findByEmail(verifyOtpRequest.getEmail()).orElseThrow(
                () -> new NotFoundException("Not Found")
        );

        if(savedOtpUser.getExpiryTime().isBefore(LocalDateTime.now())){
            throw new NotFoundException("OTP has expired! Please click resend OTP");
        }

        if(!savedOtpUser.getOtp().equals(verifyOtpRequest.getOtp())){
            throw new NotFoundException("Invalid OTP");
        }
        savedOtpUser.setVerified(true);
        otpRepository.save(savedOtpUser);

        return Response.builder().status(200).message("Email verified successfully").build();
    }
}

