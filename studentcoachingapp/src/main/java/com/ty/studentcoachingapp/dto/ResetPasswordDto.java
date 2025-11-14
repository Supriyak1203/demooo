// ResetPasswordDto.java
package com.ty.studentcoachingapp.dto;

import lombok.Data;

@Data
public class ResetPasswordDto {
    private String email;
    private String newPassword;
}
