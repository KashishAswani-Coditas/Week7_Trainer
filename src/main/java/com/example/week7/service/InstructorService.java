package com.example.week7.service;

import com.example.week7.entity.Instructor;
import com.example.week7.repository.InstructorRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class InstructorService {

    private final InstructorRepo repo;

    public InstructorService(InstructorRepo repo){
        this.repo = repo;
    }

    public Instructor create(Instructor instructor){
        instructor.setCourses();
        return repo.save(instructor);
    }

    public Instructor get(int id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));
    }

    public Instructor update(int id, Instructor updated){
        Instructor instructor = get(id);
        instructor.setName(updated.getName());
        return repo.save(instructor);
    }

    public void delete(int id){
        repo.deleteById(id);
    }

    // delete profile only
    public void deleteProfile(int id){
        Instructor instructor = get(id);
        instructor.setProfile(null);
    }
}