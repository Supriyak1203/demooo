package com.ty.studentcoachingapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ty.studentcoachingapp.dto.*;
import com.ty.studentcoachingapp.entity.User;
import com.ty.studentcoachingapp.service.AuthenticationService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    // ✅ Register new user
    @PostMapping("/signup")
    public ResponseEntity<?> register(@RequestBody RegisterUserDto registerUserDto) {
        User registeredUser = authenticationService.signup(registerUserDto);
        return ResponseEntity.ok(registeredUser);
    }

    // ✅ Login user (Admin/Teacher/User)
    @PostMapping("/signin")
    public ResponseEntity<AuthResponseDto> authenticate(@RequestBody LoginUserDto loginUserDto) {
        AuthResponseDto response = authenticationService.authenticate(loginUserDto);
        return ResponseEntity.ok(response);
    }

    // ✅ Reset password
    @PutMapping("/resetpassword")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordDto resetPasswordDto) {
        authenticationService.resetPassword(resetPasswordDto);
        return ResponseEntity.ok("Password reset successful");
    }
}
