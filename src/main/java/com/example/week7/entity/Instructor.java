package com.example.week7.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "instructor_profile_id")
    @JsonManagedReference
    private InstructorProfile profile;

    @OneToMany(mappedBy = "instructor",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Course> courses = new ArrayList<>();

    public Instructor() {}

    public Instructor(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addCourse(Course course){
        if (courses == null) {
            courses = new ArrayList<>();
        }
        courses.add(course);
        course.setInstructor(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public InstructorProfile getProfile() {
        return profile;
    }

    public void setProfile(InstructorProfile profile) {
        this.profile = profile;

        if (profile != null) {
            profile.setInstructor(this);
        }
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}