package com.ty.studentcoachingapp.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ty.studentcoachingapp.dto.*;
import com.ty.studentcoachingapp.entity.User;
import com.ty.studentcoachingapp.exception.*;
import com.ty.studentcoachingapp.repo.UserRepo;

@Service
public class AuthenticationService {

    private final UserRepo userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UserRepo userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // ✅ Sign up new user
    public User signup(RegisterUserDto input) {
        String email = input.getEmail().trim().toLowerCase();

        if (!input.getPassword().equals(input.getConfirmPassword())) {
            throw new PasswordMismatchException("Passwords do not match");
        }

        if (userRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = new User();
        user.setName(input.getName().trim());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(input.getPassword()));

        // Assign role properly
        if (input.getRole() != null) {
            String role = input.getRole().toUpperCase();
            switch (role) {
                case "ADMIN": user.setRole("ADMIN"); break;
                case "TEACHER": user.setRole("TEACHER"); break;
                default: user.setRole("USER");
            }
        } else {
            user.setRole("USER");
        }

        User saved = userRepository.save(user);
        saved.setPassword(null); // hide encoded password in response
        return saved;
    }

    // ✅ Authenticate existing user
    public AuthResponseDto authenticate(LoginUserDto input) {
        String email = input.getEmail().trim().toLowerCase();

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, input.getPassword())
        );

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        return new AuthResponseDto(
        	    token,
        	    user.getRole(),
        	    user.getName(),
        	    user.getEmail()    // ✅ ADD THIS
        	);

    }

    // ✅ Reset password
    public User resetPassword(ResetPasswordDto input) {
        String email = input.getEmail().trim().toLowerCase();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (input.getNewPassword() == null || input.getNewPassword().isBlank()) {
            throw new IllegalArgumentException("New password cannot be empty");
        }

        user.setPassword(passwordEncoder.encode(input.getNewPassword()));
        return userRepository.save(user);
    }
}
