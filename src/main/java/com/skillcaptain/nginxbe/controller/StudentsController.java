package com.skillcaptain.nginxbe.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentsController {

    @GetMapping
    public List<Map<String, Object>> getStudents() {
        return List.of(
                Map.of("id", 1, "name", "Alice Johnson", "email", "alice@example.com"),
                Map.of("id", 2, "name", "Bob Smith", "email", "bob@example.com"),
                Map.of("id", 3, "name", "Carol White", "email", "carol@example.com"),
                Map.of("id", 4, "name", "David Brown", "email", "david@example.com")
        );
    }
}
