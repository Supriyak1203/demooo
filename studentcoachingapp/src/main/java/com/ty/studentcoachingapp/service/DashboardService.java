package com.ty.studentcoachingapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ty.studentcoachingapp.dto.DashboardOverview;
import com.ty.studentcoachingapp.repo.AssignmentRepo;
import com.ty.studentcoachingapp.repo.AttendanceRepo;
import com.ty.studentcoachingapp.repo.CourseRepo;

@Service
public class DashboardService {

    @Autowired
    private CourseRepo courseRepo;

    @Autowired
    private AttendanceRepo attendanceRepo;

    @Autowired
    private AssignmentRepo assignmentRepo;

    public DashboardOverview getOverview(String email) {

        int totalCourses = courseRepo.countByStudentEmail(email);

        int totalAttendance = attendanceRepo.countByStudentEmail(email);
        int presentDays = attendanceRepo.countByStudentEmailAndStatus(email, "Present");

        double attendancePercentage = 
            totalAttendance == 0 ? 0 : (presentDays * 100.0 / totalAttendance);

        int pendingAssignments = assignmentRepo.countByStudentEmailAndStatus(email, "Pending");

        return new DashboardOverview(totalCourses, attendancePercentage, pendingAssignments);
    }
}
