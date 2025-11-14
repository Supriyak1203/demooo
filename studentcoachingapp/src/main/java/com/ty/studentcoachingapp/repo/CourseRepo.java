package com.ty.studentcoachingapp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.studentcoachingapp.entity.Course;

public interface CourseRepo extends JpaRepository<Course, Long> {
	 List<Course> findByStudentEmail(String email);

	int countByStudentEmail(String email);

	
}

