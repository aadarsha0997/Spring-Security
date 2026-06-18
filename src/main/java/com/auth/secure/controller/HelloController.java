package com.auth.secure.controller;


import com.auth.secure.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HelloController {

    List<Student> students= new ArrayList<>(List.of(
            new Student(1,"Ayush",70),
            new Student(2,"Sagar",100)
    ));

    @GetMapping("/")
    public List<Student> getStudents(){
        return students;
    }

    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }

}