package com.example.learningplatform.controller;

import com.example.learningplatform.model.Course;
import com.example.learningplatform.model.Enrollment;
import com.example.learningplatform.model.User;
import com.example.learningplatform.service.CourseService;
import com.example.learningplatform.service.EnrollmentService;
import com.example.learningplatform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private CourseService courseService;

    private UserService userService;

    private EnrollmentService enrollmentService;

    @Autowired
    public CourseController(CourseService courseService,UserService userService,EnrollmentService enrollmentService){
        this.courseService=courseService;
        this.userService=userService;
        this.enrollmentService=enrollmentService;
    }

    @GetMapping
    public String listCourses(Model model)
    {
        model.addAttribute("courses",courseService.getAllCourses());
        return "course-list";
    }

    @GetMapping("/add")
    public String showCourseForm(Model model){
        model.addAttribute("course",new Course());
        return "course-form";
    }

    @PostMapping("/save")
    public String saveCourse(@Valid @ModelAttribute Course course, BindingResult result, Principal principal){

        if (result.hasErrors()){
            System.out.println("has errors");
            return "course-form";
        }

        User instructor=userService.getUserByEmail(principal.getName());
        course.setInstructor(instructor);
        courseService.saveCourse(course);
        return "redirect:/dashboard";
    }

    @GetMapping("edit/{id}")
    public String editCourse(@PathVariable long id, Model model){
        Course course=courseService.getCourseById(id);
        model.addAttribute("course",course);
        return "course-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable long id,Model model,Principal principal){
        List<Enrollment>enrollments=enrollmentService.getEnrollmentsByCourse(courseService.getCourseById(id));
        for (Enrollment enrollment:enrollments){
            enrollmentService.deleteById(enrollment.getId());
        }
        courseService.deleteCourse(id);

        User user= userService.getUserByEmail(principal.getName());
        if(user.getRole().equals("INSTRUCTOR"))
            return "redirect:/dashboard";
        return "redirect:/courses";
    }

}
