package com.affixus.practice1.controller1compact;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@RestController
@RequestMapping("/students")
public class StudentController {
    
    @GetMapping("/1")
    public Student getStudent() {
        var student = new Student(1, "John Doe", 20);
        return student;
    }
}


record Student(int id, String name, int age) {}


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class StudentV1 {
    private int id;
    private String name;
    private int age;
}