package com.example.CourseRegisterProject.repository;

import com.example.CourseRegisterProject.model.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<Courses,String> {

}
