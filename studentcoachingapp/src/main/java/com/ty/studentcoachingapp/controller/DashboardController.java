package com.ty.studentcoachingapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.ty.studentcoachingapp.service.DashboardService;
import com.ty.studentcoachingapp.dto.DashboardOverview;


@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/overview")
    public ResponseEntity<DashboardOverview> getOverview(Authentication auth) {

        if (auth == null) {
            return ResponseEntity.status(401).build();
        }

        String email = auth.getName(); // ✅ email from JWT
        
        return ResponseEntity.ok(service.getOverview(email));
    }
}
