package com.ty.studentcoachingapp.service;




import org.springframework.stereotype.Service;

import com.ty.studentcoachingapp.entity.Course;
import com.ty.studentcoachingapp.entity.Report;
import com.ty.studentcoachingapp.entity.Student;
import com.ty.studentcoachingapp.repo.CourseRepo;
import com.ty.studentcoachingapp.repo.ReportRepo;
import com.ty.studentcoachingapp.repo.StudentRepo;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class AdminService {

    private final StudentRepo studentRepo;
    private final CourseRepo courseRepo;
    private final ReportRepo reportRepo;

    public AdminService(StudentRepo studentRepo, CourseRepo courseRepo, ReportRepo reportRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
        this.reportRepo = reportRepo;
    }

    // ✅ Overview stats
    public Map<String, Object> getOverview() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", studentRepo.count());
        stats.put("totalCourses", courseRepo.count());
        stats.put("reportsGenerated", reportRepo.count());
        return stats;
    }

    // ✅ Students
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }

    // ✅ Courses
    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public Course addCourse(Course course) {
        return courseRepo.save(course);
    }

    // ✅ Reports
    public List<Report> getAllReports() {
        return reportRepo.findAll();
    }

    public Report addReport(Report report) {
        return reportRepo.save(report);
    }
}

