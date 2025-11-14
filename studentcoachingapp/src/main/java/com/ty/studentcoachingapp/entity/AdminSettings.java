package com.ty.studentcoachingapp.entity;

public class AdminSettings {
    private String adminName;
    private String email;
    private String theme;
    private boolean notifications;

    public AdminSettings() {}
    public AdminSettings(String adminName, String email, String theme, boolean notifications) {
        this.adminName = adminName;
        this.email = email;
        this.theme = theme;
        this.notifications = notifications;
    }
	public String getAdminName() {
		return adminName;
	}
	public void setAdminName(String adminName) {
		this.adminName = adminName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTheme() {
		return theme;
	}
	public void setTheme(String theme) {
		this.theme = theme;
	}
	public boolean isNotifications() {
		return notifications;
	}
	public void setNotifications(boolean notifications) {
		this.notifications = notifications;
	}

}
