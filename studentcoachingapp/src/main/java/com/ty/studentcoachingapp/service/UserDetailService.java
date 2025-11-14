package com.ty.studentcoachingapp.service;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.ty.studentcoachingapp.repo.UserRepo;
import com.ty.studentcoachingapp.entity.User;

@Service
public class UserDetailService implements UserDetailsService {

    private final UserRepo userRepo;

    public UserDetailService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole()) // expects uppercase roles like ADMIN or USER
                .build();
    }
}
