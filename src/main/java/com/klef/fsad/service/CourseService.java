package com.klef.fsad.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.entity.Course;
import com.klef.fsad.repository.CourseRepository;

@Service
public class CourseService
{
    @Autowired
    private CourseRepository repo;

    public Course addCourse(Course course)
    {
        return repo.save(course);
    }

    public List<Course> viewAllCourses()
    {
        return repo.findAll();
    }

    public Optional<Course> viewCourse(int id)
    {
        return repo.findById(id);
    }

    public Course updateCourse(Course course)
    {
        return repo.save(course);
    }

    public void deleteCourse(int id)
    {
        repo.deleteById(id);
    }

    public List<Course> searchByTitle(String title)
    {
        return repo.findByTitleContaining(title);
    }
}