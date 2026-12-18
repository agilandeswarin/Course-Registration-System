package com.example.CourseRegisterProject.dto;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data

@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    private String username;

    private String password;


}
