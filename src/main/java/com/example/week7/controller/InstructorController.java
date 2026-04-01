package com.example.week7.controller;

import com.example.week7.entity.Instructor;
import com.example.week7.service.InstructorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService service;

    public InstructorController(InstructorService service){
        this.service = service;
    }

    @PostMapping
    public Instructor create(@RequestBody Instructor instructor){

        return service.create(instructor);
    }

    @GetMapping("/{id}")
    public Instructor get(@PathVariable int id){
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Instructor update(@PathVariable int id,
                             @RequestBody Instructor instructor){
        return service.update(id,instructor);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        service.delete(id);
        return "Deleted";
    }

    @DeleteMapping("/{id}/profile")
    public String deleteProfile(@PathVariable int id){
        service.deleteProfile(id);
        return "Profile deleted";
    }

}