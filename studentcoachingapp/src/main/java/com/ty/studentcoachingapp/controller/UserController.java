// In UserController.java
package com.ty.studentcoachingapp.controller;

import com.ty.studentcoachingapp.entity.User;
import com.ty.studentcoachingapp.repo.UserRepo;
import com.ty.studentcoachingapp.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@CrossOrigin
public class UserController {

    private final UserRepo userRepo;
    private final JwtService jwtService;

    public UserController(UserRepo userRepo, JwtService jwtService) {
        this.userRepo = userRepo;
        this.jwtService = jwtService;
    }

    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String email = jwtService.extractUsername(token);
        return userRepo.findByEmail(email)
                .map(user -> {
                    user.setPassword(null); // hide password
                    return ResponseEntity.ok(user);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
