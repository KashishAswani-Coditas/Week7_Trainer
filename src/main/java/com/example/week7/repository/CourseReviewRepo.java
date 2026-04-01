package com.example.week7.repository;

import com.example.week7.entity.CourseReview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseReviewRepo extends JpaRepository<CourseReview,Integer> {
}