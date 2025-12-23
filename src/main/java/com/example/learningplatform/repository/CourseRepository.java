package com.example.learningplatform.repository;

import com.example.learningplatform.model.Course;
import com.example.learningplatform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course,Long> {
    List<Course> findByInstructor(User instructor);
}
