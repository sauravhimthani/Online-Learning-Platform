package com.example.learningplatform.controller;

import com.example.learningplatform.model.Course;
import com.example.learningplatform.model.Enrollment;
import com.example.learningplatform.model.User;
import com.example.learningplatform.repository.UserRepository;
import com.example.learningplatform.service.CourseService;
import com.example.learningplatform.service.EnrollmentService;
import com.example.learningplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    UserService userService;

    EnrollmentService enrollmentService;

    CourseService courseService;

    @Autowired
    public UserController(UserService userService,EnrollmentService enrollmentService,CourseService courseService){
        this.userService=userService;
        this.enrollmentService=enrollmentService;
        this.courseService=courseService;
    }

    @GetMapping
    public String manageUsers(Model model)
    {
        model.addAttribute("users",userService.findAllUsers());
        return "user-list";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable long id)
    {
        User user=userService.findUserById(id);
        String role=user.getRole();
        if(role.equals("STUDENT")){
            List<Enrollment>enrollments=enrollmentService.getEnrollmentsByStudent(user);
            for (int i = 0; i < enrollments.size(); i++) {
                enrollmentService.deleteById(enrollments.get(i).getId());
            }
        }
        else if(role.equals("INSTRUCTOR")){
            List<Course>courses=courseService.getCoursesByInstructor(user);
            for (Course course:courses)
            {
                course.setInstructor(null);
                courseService.saveCourse(course);
            }
        }

        userService.deleteUser(user);
        return "redirect:/users";
    }

}
