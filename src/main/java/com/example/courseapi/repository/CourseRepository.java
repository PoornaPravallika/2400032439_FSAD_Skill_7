package com.example.courseapi.repository;

import com.example.courseapi.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    // Search by title (for search API)
    List<Course> findByTitleContainingIgnoreCase(String title);
}