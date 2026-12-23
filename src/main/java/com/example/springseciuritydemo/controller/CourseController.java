package com.example.springseciuritydemo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @GetMapping
    public Map<String, String> getCourses() {
        return Map.of("message", "Courses accessed successfully");
    }

    @PostMapping
    public Map<String, String> createCourse() {
        return Map.of("message", "Course created successfully by Instructor");
    }
}
