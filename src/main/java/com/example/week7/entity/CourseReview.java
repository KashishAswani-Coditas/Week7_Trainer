package com.example.week7.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class CourseReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int review_Id;
    private String review;

    @ManyToOne(cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    @JoinColumn(name = "course_id")
    @JsonBackReference
    private Course course;

    public CourseReview() {
    }
    public CourseReview(String review) {
        this.review = review;
    }
    public int getReview_Id() {
        return review_Id;
    }
    public void setReview_Id(int review_Id) {
        this.review_Id = review_Id;
    }
    public String getReview() {
        return review;
    }
    public void setReview(String review) {
        this.review = review;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}