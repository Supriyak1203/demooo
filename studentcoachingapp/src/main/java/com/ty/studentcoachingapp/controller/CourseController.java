package com.ty.studentcoachingapp.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.ty.studentcoachingapp.entity.Course;
import com.ty.studentcoachingapp.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping("/user")
    public ResponseEntity<List<Course>> getUserCourses(Authentication auth) {
        if (auth == null) return ResponseEntity.status(401).build();
        String email = auth.getName();
        return ResponseEntity.ok(service.getByEmail(email));
    }

    @PostMapping
    public ResponseEntity<Course> addCourse(Authentication auth, @RequestBody Course course) {
        if (auth == null) return ResponseEntity.status(401).build();
        course.setStudentEmail(auth.getName()); // set email from JWT
        return ResponseEntity.ok(service.addCourse(course));
    }
}
