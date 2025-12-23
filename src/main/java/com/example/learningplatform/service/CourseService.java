package com.example.learningplatform.service;

import com.example.learningplatform.model.Course;
import com.example.learningplatform.model.User;
import com.example.learningplatform.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    public CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository){
        this.courseRepository=courseRepository;
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public List<Course> getCoursesByInstructor(User instructor){
        return courseRepository.findByInstructor(instructor);
    }

    public Course getCourseById(long id){
        Optional<Course>course=courseRepository.findById(id);
        return course.orElse(null);
    }

    public void saveCourse(Course course){
        courseRepository.save(course);
    }

    public void deleteCourse(long id){
        courseRepository.deleteById(id);
    }

    public long count(){
        return courseRepository.count();
    }

}
