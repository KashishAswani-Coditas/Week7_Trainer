package com.example.week7.service;

import com.example.week7.entity.Course;
import com.example.week7.entity.CourseReview;
import com.example.week7.entity.Instructor;
import com.example.week7.repository.CourseRepo;
import com.example.week7.repository.InstructorRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CourseService {

    private final CourseRepo courseRepo;
    private final InstructorRepo instructorRepo;

    public CourseService(CourseRepo courseRepo,
                         InstructorRepo instructorRepo){
        this.courseRepo = courseRepo;
        this.instructorRepo = instructorRepo;
    }

    public Course createCourse(int instructorId, Course course){

        Instructor instructor = instructorRepo.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        course.setInstructor(instructor);

        return courseRepo.save(course);
    }

    public Course get(int id){
        return courseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public Course update(int id, Course updated){
        Course course = get(id);
        course.setCourseName(updated.getCourseName());
        return courseRepo.save(course);
    }

    public void delete(int id){
        courseRepo.deleteById(id);
    }

    public Course addReview(int courseId, CourseReview review){

        Course course = get(courseId);
        course.addReview(review);

        return courseRepo.save(course);
    }
}