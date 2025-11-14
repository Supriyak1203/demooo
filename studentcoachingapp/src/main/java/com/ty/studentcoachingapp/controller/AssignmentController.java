package com.ty.studentcoachingapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import com.ty.studentcoachingapp.entity.Assignment;
import com.ty.studentcoachingapp.service.AssignmentService;

import java.util.List;

@RestController
@RequestMapping("/assignments")
@CrossOrigin(origins = "*") // or your front-end origin
public class AssignmentController {

    private final AssignmentService service;

    public AssignmentController(AssignmentService service) {
        this.service = service;
    }

    // === For authenticated student: get their assignments by email from JWT ===
    @GetMapping("/user")
    public ResponseEntity<List<Assignment>> getUserAssignments(Authentication authentication) {
        String email = authentication.getName(); 
        System.out.println("Logged in user email: " + email);
        return ResponseEntity.ok(service.getAssignmentsByEmail(email));
    }


    // === Create new assignment (Admin/Teacher) - optionally allow student to create for testing ===
    @PostMapping
    public ResponseEntity<Assignment> createAssignment(@RequestBody Assignment a) {
        Assignment saved = service.create(a);
        return ResponseEntity.ok(saved);
    }

    // === Get assignment by id (admin/owner) ===
    @GetMapping("/{id}")
    public ResponseEntity<Assignment> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // === Update assignment (admin/teacher) ===
    @PutMapping("/{id}")
    public ResponseEntity<Assignment> update(@PathVariable Long id, @RequestBody Assignment a) {
        return ResponseEntity.ok(service.update(id, a));
    }

    // === Delete assignment (admin) ===
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // === Student marks his assignment as submitted ===
    @PostMapping("/submit/{id}")
    public ResponseEntity<Assignment> submit(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        Assignment updated = service.markAsSubmitted(id, email);
        return ResponseEntity.ok(updated);
    }
}
