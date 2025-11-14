package com.ty.studentcoachingapp.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.studentcoachingapp.entity.Attendance;

public interface AttendanceRepo extends JpaRepository<Attendance, Long> {
	List<Attendance> findByStudentEmail(String email);

	int countByStudentEmail(String email);

	int countByStudentEmailAndStatus(String email, String string);
}
