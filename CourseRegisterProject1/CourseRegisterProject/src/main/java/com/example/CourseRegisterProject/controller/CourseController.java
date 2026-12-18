package com.example.CourseRegisterProject.controller;

import com.example.CourseRegisterProject.model.CourseRegistry;
import com.example.CourseRegisterProject.model.Courses;
import com.example.CourseRegisterProject.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {

    @Autowired
    CourseService courseService;

    // Available courses

   @GetMapping("/courses")

    public List<Courses> getCourses(){
       return courseService.getCourses();
   }



    // Enrolled Students

    @GetMapping("/courses/enrolled")

    public List<CourseRegistry> getenrolledCourse(){
        return courseService.getenrolledCourse();
    }



   // Register Course

    @PostMapping("/courses/register")

    public String courseRegister(@RequestParam("name") String name,
                                 @RequestParam("emailId") String emailId,
                                 @RequestParam("courseName")String courseName){

       courseService.courseRegister(name,emailId,courseName);
       return "Congratulation!!!"+name+" Successfully enrolled the "+courseName;
    }






     // Home page

    @GetMapping("/")

    public String home(){
       return "Home Page!!!";
    }
}
