package com.ty.studentcoachingapp.dto;

public class DashboardOverview {
    private int totalCourses;
    private double attendancePercentage;
    private int assignmentsPending;

    public DashboardOverview(int totalCourses, double attendancePercentage, int assignmentsPending) {
        this.totalCourses = totalCourses;
        this.attendancePercentage = attendancePercentage;
        this.assignmentsPending = assignmentsPending;
    }

    public int getTotalCourses() { return totalCourses; }
    public double getAttendancePercentage() { return attendancePercentage; }
    public int getAssignmentsPending() { return assignmentsPending; }
    public void setAttendancePercentage(double attendancePercentage) {
        
        this.attendancePercentage = Math.round(attendancePercentage * 100.0) / 100.0;
    }
}
