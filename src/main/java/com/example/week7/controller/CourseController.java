package com.example.week7.controller;

import com.example.week7.entity.Course;
import com.example.week7.entity.CourseReview;
import com.example.week7.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping("/instructor/{id}")
    public Course create(@PathVariable int id,
                         @RequestBody Course course) {
        return service.createCourse(id, course);
    }

    @PostMapping("/{id}/review")
    public Course addReview(@PathVariable int id,
                            @RequestBody CourseReview review) {
        return service.addReview(id, review);
    }

    @GetMapping("/{id}")
    public Course get(@PathVariable int id) {
        return service.get(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Deleted";
    }
}