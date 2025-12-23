package com.example.learningplatform.repository;

import com.example.learningplatform.model.Course;
import com.example.learningplatform.model.Enrollment;
import com.example.learningplatform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> {
    List<Enrollment> findByStudent(User student);
    List<Enrollment> findByCourse(Course course);
    boolean existsByCourseIdAndStudentId(Long courseId, Long studentId);
}
