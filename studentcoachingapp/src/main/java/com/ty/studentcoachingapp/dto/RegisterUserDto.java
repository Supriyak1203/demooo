// RegisterUserDto.java
package com.ty.studentcoachingapp.dto;

import lombok.Data;

@Data
public class RegisterUserDto {
    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private String role; // ADMIN, TEACHER, USER
}
