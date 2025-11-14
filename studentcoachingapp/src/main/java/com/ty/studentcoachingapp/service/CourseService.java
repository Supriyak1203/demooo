package com.ty.studentcoachingapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ty.studentcoachingapp.entity.Course;
import com.ty.studentcoachingapp.repo.CourseRepo;

@Service
public class CourseService {

    private final CourseRepo repo;

    public CourseService(CourseRepo repo) {
        this.repo = repo;
    }

    public List<Course> getByEmail(String email) {
        return repo.findByStudentEmail(email);
    }

    public Course addCourse(Course course) {
        return repo.save(course);
    }
}
