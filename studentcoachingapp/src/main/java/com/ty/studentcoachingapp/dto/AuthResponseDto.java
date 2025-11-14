// AuthResponseDto.java
package com.ty.studentcoachingapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDto {
    private String token;
    private String role;
    private String name;
    private String email;
}
