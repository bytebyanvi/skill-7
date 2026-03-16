package com.klef.fsad.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.entity.Course;
import com.klef.fsad.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController
{
    @Autowired
    private CourseService service;

    // Add Course
    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody Course course)
    {
        Course c = service.addCourse(course);
        return new ResponseEntity<>(c, HttpStatus.CREATED);
    }

    // View all courses
    @GetMapping("/all")
    public ResponseEntity<List<Course>> getAllCourses()
    {
        return new ResponseEntity<>(service.viewAllCourses(), HttpStatus.OK);
    }

    // View course by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable int id)
    {
        Optional<Course> course = service.viewCourse(id);

        if(course.isPresent())
            return new ResponseEntity<>(course.get(), HttpStatus.OK);
        else
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    // Update course
    @PutMapping("/update")
    public ResponseEntity<?> updateCourse(@RequestBody Course course)
    {
        service.updateCourse(course);
        return new ResponseEntity<>("Course Updated Successfully", HttpStatus.OK);
    }

    // Delete course
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id)
    {
        service.deleteCourse(id);
        return new ResponseEntity<>("Course Deleted Successfully", HttpStatus.OK);
    }

    // Search by title
    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> searchCourse(@PathVariable String title)
    {
        return new ResponseEntity<>(service.searchByTitle(title), HttpStatus.OK);
    }
}