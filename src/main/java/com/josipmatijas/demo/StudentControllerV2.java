package com.josipmatijas.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class StudentControllerV2 {

    @GetMapping(value = "api/{version}/students", version = "2")
    public List<Student> getStudents() {
        return List.of(
            new Student(1L, "Pete", 21),
            new Student(2L, "George", 25)
        );
    }
}
