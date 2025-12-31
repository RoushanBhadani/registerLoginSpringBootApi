package com.registerloginsystem.registerandlogin.controller;

import com.registerloginsystem.registerandlogin.dto.LoginRequest;
import com.registerloginsystem.registerandlogin.dto.RegistrationRequest;
import com.registerloginsystem.registerandlogin.dto.Response;
import com.registerloginsystem.registerandlogin.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Response> registerUser(@Valid @RequestBody RegistrationRequest registrationRequest) {
        return ResponseEntity.ok((userService.registerUser(registrationRequest)));
    }

    @PostMapping("/login")
    public ResponseEntity<Response> loginUser(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(userService.loginUser(loginRequest));
    }

    @PostMapping("/superadmin/register")
    @PreAuthorize("hasAuthority('SUPERADMIN')")
    public ResponseEntity<Response> registerBySuperAdmin(@Valid @RequestBody RegistrationRequest registrationRequest) {
        return ResponseEntity.ok(userService.registerBySuperAdmin(registrationRequest));
    }

    @PostMapping("/superadmin/deactive/{id}")
    @PreAuthorize("hasAuthority('SUPERADMIN')")
    public ResponseEntity<Response> deactivateUserBySuperAdmin(@PathVariable Long id) {
        return ResponseEntity.ok(userService.deactivateUserBySuperAdmin(id));
    }

    @PostMapping("/superadmin/active/{id}")
    @PreAuthorize("hasAuthority('SUPERADMIN')")
    public ResponseEntity<Response> activateUserBySuperAdmin(@PathVariable Long id) {
        return ResponseEntity.ok(userService.activateUserBySuperAdmin(id));
    }
}
