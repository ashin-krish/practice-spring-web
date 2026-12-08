package com.example.jparelation.controller;


import com.example.jparelation.entity.Student;
import com.example.jparelation.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/std")
public class Controller {

    StudentService studentService;

    Controller(StudentService studentService)
    {
        this.studentService=studentService;
    }

    @PostMapping
    public ResponseEntity<Student> register(@RequestBody Student student)
    {

        studentService.registerStudent(student);

        return ResponseEntity.ok(student);
    }

}
