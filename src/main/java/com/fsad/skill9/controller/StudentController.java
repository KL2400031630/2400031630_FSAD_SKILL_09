package com.fsad.skill9.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.fsad.skill9.exception.StudentNotFoundException;
import com.fsad.skill9.model.Student;

@RestController
public class StudentController {

    List<Student> students = Arrays.asList(
            new Student(1, "Sam", "CSE"),
            new Student(2, "Rahul", "AI")
    );

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException("Student with ID " + id + " not found"));
    }
}