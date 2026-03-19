package com.example.courseapi.service;

import com.example.courseapi.model.Course;
import com.example.courseapi.repository.CourseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository repo;

    @Override
    public Course addCourse(Course course) {
        return repo.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        Optional<Course> existing = repo.findById(id);

        if (existing.isPresent()) {
            Course c = existing.get();
            c.setTitle(course.getTitle());
            c.setDuration(course.getDuration());
            c.setFee(course.getFee());
            return repo.save(c);
        }
        return null;
    }

    @Override
    public void deleteCourse(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Course> searchCourses(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }
}