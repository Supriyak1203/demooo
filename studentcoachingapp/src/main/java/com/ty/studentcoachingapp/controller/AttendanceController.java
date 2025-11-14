package com.ty.studentcoachingapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.ty.studentcoachingapp.entity.Attendance;
import com.ty.studentcoachingapp.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @GetMapping("/user")
    public ResponseEntity<List<Attendance>> getUserAttendance(Authentication auth) {
        if (auth == null) {
            return ResponseEntity.status(401).build(); // JWT missing
        }
        String email = auth.getName();
        return ResponseEntity.ok(service.getByEmail(email));
    }

    @PostMapping
    public ResponseEntity<Attendance> addAttendance(@RequestBody Attendance attendance) {
        return ResponseEntity.ok(service.addAttendance(attendance));
    }
}
