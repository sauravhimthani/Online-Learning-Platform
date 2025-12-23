package com.example.learningplatform.controller;

import com.example.learningplatform.model.Course;
import com.example.learningplatform.model.User;
import com.example.learningplatform.service.CourseService;
import com.example.learningplatform.service.EnrollmentService;
import com.example.learningplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {

    private EnrollmentService enrollmentService;

    private UserService userService;

    private CourseService courseService;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService){
        this.enrollmentService=enrollmentService;
    }

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Autowired
    public void setCourseService(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/enroll/{courseId}")
    public String enrollCourse(@PathVariable Long courseId, Principal principal, RedirectAttributes redirectAttributes){
        User student=userService.getUserByEmail(principal.getName());
        Course course=courseService.getCourseById(courseId);

        if(enrollmentService.existsByCourseIdAndStudentId(courseId,student.getId())){
            redirectAttributes.addAttribute("enrolled", courseId);
            redirectAttributes.addFlashAttribute("message", "You are already enrolled in this course!");
            redirectAttributes.addFlashAttribute("messageType", "info");
            return "redirect:/courses";
        }

        enrollmentService.enrollStudent(student,course);

        redirectAttributes.addAttribute("enrolled", courseId);
        redirectAttributes.addFlashAttribute("message", "You have successfully enrolled!");
        redirectAttributes.addFlashAttribute("messageType", "success");

        return "redirect:/courses";
    }

}
