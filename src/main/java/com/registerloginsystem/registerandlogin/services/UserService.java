package com.registerloginsystem.registerandlogin.services;

import com.registerloginsystem.registerandlogin.dto.LoginRequest;
import com.registerloginsystem.registerandlogin.dto.RegistrationRequest;
import com.registerloginsystem.registerandlogin.dto.Response;

import java.util.List;

public interface UserService {
    Response registerBySuperAdmin(RegistrationRequest registrationRequest);
    Response deactivateUserBySuperAdmin(Long id);
    Response activateUserBySuperAdmin(Long id);
    Response registerUser(RegistrationRequest registrationRequest);
    Response loginUser(LoginRequest loginRequest);
    Response getAllUsers();
}
