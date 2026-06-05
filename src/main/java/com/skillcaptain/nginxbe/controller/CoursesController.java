package com.skillcaptain.nginxbe.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CoursesController {

    @GetMapping
    public List<Map<String, Object>> getCourses() {
        return List.of(
                Map.of("id", 1, "name", "Java Fundamentals", "duration", "8 weeks"),
                Map.of("id", 2, "name", "Spring Boot Mastery", "duration", "10 weeks"),
                Map.of("id", 3, "name", "React for Beginners", "duration", "6 weeks"),
                Map.of("id", 4, "name", "DevOps with Docker & Kubernetes", "duration", "12 weeks")
        );
    }
}
