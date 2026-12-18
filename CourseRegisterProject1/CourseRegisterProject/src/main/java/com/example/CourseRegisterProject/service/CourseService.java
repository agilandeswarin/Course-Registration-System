package com.example.CourseRegisterProject.service;

import com.example.CourseRegisterProject.model.CourseRegistry;
import com.example.CourseRegisterProject.model.Courses;
import com.example.CourseRegisterProject.repository.CourseRegistryRepo;
import com.example.CourseRegisterProject.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {


    @Autowired
    CourseRepo courseRepo;

    @Autowired
    CourseRegistryRepo courseRegistryRepo;


    public List<Courses> getCourses() {
        return courseRepo.findAll();
    }





    public List<CourseRegistry> getenrolledCourse() {
        return courseRegistryRepo.findAll();
    }




    public void courseRegister(String name, String emailId, String courseName) {

        CourseRegistry courseRegistry=new CourseRegistry(name,emailId,courseName);
        courseRegistryRepo.save(courseRegistry);
    }
}
