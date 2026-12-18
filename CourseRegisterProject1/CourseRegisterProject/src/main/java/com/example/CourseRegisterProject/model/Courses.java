package com.example.CourseRegisterProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Courses {

  @Id
    private String courseId;
    private String courseName;
    private String trainer;
    private int DurationInWeeks;
}
