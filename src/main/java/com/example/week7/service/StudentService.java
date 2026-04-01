package com.example.week7.service;

import com.example.week7.entity.Course;
import com.example.week7.entity.Student;
import com.example.week7.repository.CourseRepo;
import com.example.week7.repository.StudentRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class StudentService {

    private final StudentRepo studentRepo;
    private final CourseRepo courseRepo;

    public StudentService(StudentRepo studentRepo,
                          CourseRepo courseRepo){
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    public Student create(Student student){
        return studentRepo.save(student);
    }

    public Student get(int id){
        return studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public void enroll(int studentId, int courseId){

        Student student = get(studentId);
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.addStudent(student);
    }
}