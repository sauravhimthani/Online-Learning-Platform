package com.example.learningplatform.service;

import com.example.learningplatform.model.Course;
import com.example.learningplatform.model.Enrollment;
import com.example.learningplatform.model.User;
import com.example.learningplatform.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    private EnrollmentRepository enrollmentRepository;

    @Autowired
    public EnrollmentService(EnrollmentRepository enrollmentRepository){
        this.enrollmentRepository=enrollmentRepository;
    }

    public void enrollStudent(User student, Course course){

        Enrollment enrollment=new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(LocalDate.now());
        enrollmentRepository.save(enrollment);

    }

    public List<Enrollment> getEnrollmentsByStudent(User student){
        return enrollmentRepository.findByStudent(student);
    }

    public boolean existsByCourseIdAndStudentId(Long courseId,Long studentId){

        return enrollmentRepository.existsByCourseIdAndStudentId(courseId, studentId);

    }

    public void deleteById(long id){
        enrollmentRepository.deleteById(id);
    }

    public List<Enrollment> getEnrollmentsByCourse(Course course){
        return enrollmentRepository.findByCourse(course);
    }

    public long count(){
        return enrollmentRepository.count();
    }

}
