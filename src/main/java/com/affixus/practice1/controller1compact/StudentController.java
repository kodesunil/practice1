package com.affixus.practice1.controller1compact;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/id")
    public Student getStudent() {
        return studentService.getStudentById(1);
    }

    @GetMapping("/list")
    public List<Student> getStudentList() {
        return studentService.getStudentList();
    }   
}



@Service
class StudentService {
    
    public Student getStudentById(int id) {
        // Logic to retrieve student by ID
        var student = new Student(id, "John Doe", 20);
        return student;
    }


    public List<Student> getStudentList() {
        // Logic to retrieve list of students
        var student1 = new Student(1, "John Doe", 20);
        var student2 = new Student(2, "Jane Smith", 22);
        return List.of(student1, student2);
    }
}


record Student(int id, String name, int age) {}


