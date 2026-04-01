package com.example.week7.controller;

import com.example.week7.entity.Student;
import com.example.week7.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service){
        this.service = service;
    }

    @PostMapping
    public Student create(@RequestBody Student student){
        return service.create(student);
    }

    @PostMapping("/enroll")
    public String enroll(@RequestParam int studentId,
                         @RequestParam int courseId){

        service.enroll(studentId,courseId);

        return "Enrolled Successfully";
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable int id){
        return service.get(id);
    }

}