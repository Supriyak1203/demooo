package com.ty.studentcoachingapp.controller;




import com.ty.studentcoachingapp.entity.AdminSettings;
import com.ty.studentcoachingapp.entity.Course;
import com.ty.studentcoachingapp.entity.Report;
import com.ty.studentcoachingapp.entity.Student;
import com.ty.studentcoachingapp.service.AdminService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:5173") // your React app URL
public class AdminController {

    private final AdminService adminService;
	private AdminSettings settings;
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ✅ Overview
    @GetMapping("/overview")
    public Map<String, Object> getOverview() {
        return adminService.getOverview();
    }

    // ✅ Students
    @GetMapping("/students")
    public List<Student> getStudents() {
        return adminService.getAllStudents();
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return adminService.addStudent(student);
    }

    // ✅ Courses
    @GetMapping("/courses")
    public List<Course> getCourses() {
        return adminService.getAllCourses();
    }

    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course) {
        return adminService.addCourse(course);
    }

    // ✅ Reports
    @GetMapping("/reports")
    public List<Report> getReports() {
        return adminService.getAllReports();
    }

    @PostMapping("/reports")
    public Report addReport(@RequestBody Report report) {
        return adminService.addReport(report);
    }
    @GetMapping("/settings")
    public AdminSettings getSettings() {
        return settings;
    }

    @PostMapping("/settings")
    public AdminSettings updateSettings(@RequestBody AdminSettings newSettings) {
        this.settings = newSettings;
        return this.settings;
    }
}
