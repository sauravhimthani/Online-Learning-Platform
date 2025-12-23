package com.example.learningplatform.controller;

import com.example.learningplatform.model.Course;
import com.example.learningplatform.model.Enrollment;
import com.example.learningplatform.model.User;
import com.example.learningplatform.service.CourseService;
import com.example.learningplatform.service.EnrollmentService;
import com.example.learningplatform.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DashboardController {

    private UserService userService;

    private CourseService courseService;

    private EnrollmentService enrollmentService;

    public DashboardController(UserService userService,EnrollmentService enrollmentService,CourseService courseService){
        this.userService=userService;
        this.enrollmentService=enrollmentService;
        this.courseService=courseService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model){

        User user=userService.getUserByEmail(auth.getName());

        if(!model.containsAttribute("name")) {
            model.addAttribute("name", user.getName());
        }

        switch (user.getRole()){
            case "ADMIN":
                model.addAttribute("userCount",userService.count());
                model.addAttribute("courseCount",courseService.count());
                model.addAttribute("enrollmentCount",enrollmentService.count());
                return "admin/dashboard";
            case "INSTRUCTOR":
                model.addAttribute("myCourses",courseService.getCoursesByInstructor(user));
                return "instructor/dashboard";
            case "STUDENT":
                List<Course>courses=new ArrayList<>();
                for (Enrollment enrollment: enrollmentService.getEnrollmentsByStudent(user))
                {
                    courses.add(enrollment.getCourse());
                }
                model.addAttribute("coursesEnrolled",courses);
                return "student/dashboard";
            default:
                return "dashboard";
        }

    }

}
