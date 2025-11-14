package com.ty.studentcoachingapp.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.studentcoachingapp.entity.Report;

public interface ReportRepo extends JpaRepository<Report, Long> {}
