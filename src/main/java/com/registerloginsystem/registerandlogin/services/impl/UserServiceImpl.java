package com.registerloginsystem.registerandlogin.services.impl;

import com.registerloginsystem.registerandlogin.dto.*;
import com.registerloginsystem.registerandlogin.entities.Otp;
import com.registerloginsystem.registerandlogin.entities.User;
import com.registerloginsystem.registerandlogin.enums.Role;
import com.registerloginsystem.registerandlogin.exception.DeactiveByAdmin;
import com.registerloginsystem.registerandlogin.exception.InvalidCredential;
import com.registerloginsystem.registerandlogin.exception.NotFoundException;
import com.registerloginsystem.registerandlogin.exception.UserAlreadyExistException;
import com.registerloginsystem.registerandlogin.repositories.OtpRepository;
import com.registerloginsystem.registerandlogin.repositories.UserRepository;
import com.registerloginsystem.registerandlogin.security.JwtUtils;
import com.registerloginsystem.registerandlogin.services.NotificationService;
import com.registerloginsystem.registerandlogin.services.OtpService;
import com.registerloginsystem.registerandlogin.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final NotificationService notificationService;
    private final ModelMapper modelMapper;
    private final OtpRepository otpRepository;



    @Override
    @Transactional
    public Response registerBySuperAdmin(RegistrationRequest registrationRequest) {
        if(userRepository.findByEmail(registrationRequest.getEmail()).isPresent()){
            throw new UserAlreadyExistException("User already exist");
        }

        Otp savedOtp = otpRepository.findByEmail(registrationRequest.getEmail()).orElseThrow(
                () -> new NotFoundException("Please verify your email !")
        );

        if(!savedOtp.getVerified()){
            throw new NotFoundException("Please verify your email!");
        }

        User savedUser = User.builder()
                .firstName(registrationRequest.getFirstName())
                .lastName(registrationRequest.getLastName())
                .email(registrationRequest.getEmail())
                .phoneNumber(registrationRequest.getPhoneNumber())
                .password(passwordEncoder.encode(registrationRequest.getPassword()))
                .role(registrationRequest.getRole())
                .isVerified(savedOtp.getVerified())
                .isActive(true)
                .build();

        userRepository.save(savedUser);

        String emailBody =
                "<div style='font-family:Arial,sans-serif;background:#f4f6f8;padding:20px'>" +
                        "<div style='max-width:600px;margin:auto;background:#ffffff;padding:30px;border-radius:8px'>" +

                        "<div style='text-align:center;margin-bottom:20px'>" +
                        "<img src='https://roushan-porfolio.vercel.app/assets/images/roushan-logo.png' " +
                        "alt='Roushan Portfolio Logo' style='max-width:160px' />" +
                        "</div>" +

                        "<h2 style='color:#333'>Welcome to Roushan Portfolio</h2>" +

                        "<p>Dear <b>" + registrationRequest.getFirstName() + " " +
                        registrationRequest.getLastName() + "</b>,</p>" +

                        "<p>Your account has been <b>successfully created</b> and verified.</p>" +

                        "<p>You can now log in and start exploring the platform.</p>" +

                        "<p style='margin-top:30px'>Best regards,<br/><b>Roushan Portfolio Team</b></p>" +

                        "</div>" +
                        "</div>";


        NotificationDto notificationDto = NotificationDto.builder()
                .recipient(registrationRequest.getEmail())
                .subject("Welcome to Roushan Portfolio – Your Account Is Ready")
                .body(emailBody)
                .build();

        notificationService.sendEmail(notificationDto);

        otpRepository.deleteByEmail(registrationRequest.getEmail());
        return Response.builder().status(201).message("Registration successful").build();
    }

    @Override
    public Response deactivateUserBySuperAdmin(Long id) {
        User existUser = userRepository.findById(id).orElseThrow(
                () -> new NotFoundException("User not found")
        );
        if (!existUser.getIsActive()) {
            throw new NotFoundException("User is already deactivated");
        }

        existUser.setIsActive(false);
        userRepository.save(existUser);
        return Response.builder().status(200).message("Successfully Deactivated").build();
    }

    @Override
    public Response activateUserBySuperAdmin(Long id) {
        User existUser = userRepository.findById(id).orElseThrow(
                () -> new NotFoundException("User not found")
        );
        if (existUser.getIsActive()) {
            throw new NotFoundException("User is already active");
        }

        existUser.setIsActive(true);
        userRepository.save(existUser);
        return  Response.builder()
                .status(200)
                .message("Successfully Activated")
                .build();
    }

    @Override
    @Transactional
    public Response registerUser(RegistrationRequest registrationRequest) {
        final Role role = Role.SUPERADMIN;

        if(userRepository.findByEmail(registrationRequest.getEmail()).isPresent()){
            throw new UserAlreadyExistException("User already exist");
        }

        Otp savedOtp = otpRepository.findByEmail(registrationRequest.getEmail()).orElseThrow(
                () -> new NotFoundException("Please verify your email!")
        );

        if(!savedOtp.getVerified()){
            throw new NotFoundException("Please verify your email!");
        }

        User savedUser = User.builder()
                .firstName(registrationRequest.getFirstName())
                .lastName(registrationRequest.getLastName())
                .email(registrationRequest.getEmail())
                .phoneNumber(registrationRequest.getPhoneNumber())
                .role(role)
                .isVerified(savedOtp.getVerified())
                .password(passwordEncoder.encode(registrationRequest.getPassword()))
                .isActive(Boolean.TRUE)
                .build();

        userRepository.save(savedUser);

        String emailBody =
                "<div style='font-family:Arial,sans-serif;background:#f4f6f8;padding:20px'>" +
                        "<div style='max-width:600px;margin:auto;background:#ffffff;padding:30px;border-radius:8px'>" +

                        "<div style='text-align:center;margin-bottom:20px'>" +
                        "<img src='https://roushan-porfolio.vercel.app/assets/images/roushan-logo.png' " +
                        "alt='Roushan Portfolio Logo' style='max-width:160px' />" +
                        "</div>" +

                        "<h2 style='color:#333'>Welcome to Roushan Portfolio</h2>" +

                        "<p>Dear <b>" + registrationRequest.getFirstName() + " " +
                        registrationRequest.getLastName() + "</b>,</p>" +

                        "<p>Your account has been <b>successfully created</b> and verified.</p>" +

                        "<p>You can now log in and start exploring the platform.</p>" +

                        "<p style='margin-top:30px'>Best regards,<br/><b>Roushan Portfolio Team</b></p>" +

                        "</div>" +
                        "</div>";


        NotificationDto notificationDto = NotificationDto.builder()
                .recipient(registrationRequest.getEmail())
                .subject("Welcome to Roushan Portfolio – Your Account Is Ready")
                .body(emailBody)
                .build();

        notificationService.sendEmail(notificationDto);

        otpRepository.deleteByEmail(registrationRequest.getEmail());

        return Response.builder()
                .status(201)
                .message("User registered successfully!")
                .build();
    }

    @Override
    public Response loginUser(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(
                () -> new NotFoundException("User not found")
        );

        if(!user.getIsActive()){
            throw new DeactiveByAdmin("Your account has been deactivated! Please contact admin.");
        }

        if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())){
            throw new InvalidCredential("Invalid credential");
        }

        String token = jwtUtils.generateToken(loginRequest.getEmail());

        return Response.builder()
                .status(200)
                .message("User logged in successful")
                .token(token)
                .role(user.getRole())
                .isActive(user.getIsActive())
                .expirationDate("1 day")
                .build();
    }

    @Override
    public Response getAllUsers() {
        List<User> users = userRepository.findAll(Sort.by(Sort.Direction.DESC,"id"));
        List<UserDto> userDtos = modelMapper.map(users, new TypeToken<List<UserDto>>() {}.getType());
        return Response.builder()
                .status(200)
                .message("success")
                .usersDto(userDtos)
                .build();
    }
}
