package com.ty.studentcoachingapp.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ty.studentcoachingapp.entity.Attendance;
import com.ty.studentcoachingapp.repo.AttendanceRepo;

@Service
public class AttendanceService {

    private final AttendanceRepo repo;

    public AttendanceService(AttendanceRepo repo) {
        this.repo = repo;
    }

    public List<Attendance> getByEmail(String email) {
        return repo.findByStudentEmail(email);
    }

    public Attendance addAttendance(Attendance attendance) {
        return repo.save(attendance);
    }
}
