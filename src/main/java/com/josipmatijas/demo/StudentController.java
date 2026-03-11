package com.josipmatijas.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class StudentController {

    @GetMapping(value = "api/{version}/students", version = "1")
    public List<Student> getStudents() {
        return List.of(
            new Student(1L, "John", 20),
            new Student(2L, "Bill", 24)
        );
    }
}
