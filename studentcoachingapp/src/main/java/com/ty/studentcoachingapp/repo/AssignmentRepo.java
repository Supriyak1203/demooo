package com.ty.studentcoachingapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.ty.studentcoachingapp.entity.Assignment;

public interface AssignmentRepo extends JpaRepository<Assignment, Long> {
    List<Assignment> findByStudentEmail(String studentEmail);

	int countByStudentEmailAndStatus(String email, String string);
}
