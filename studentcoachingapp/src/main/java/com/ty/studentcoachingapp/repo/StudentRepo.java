package com.ty.studentcoachingapp.repo;




import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.studentcoachingapp.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {}