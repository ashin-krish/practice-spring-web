package com.example.jparelation.controller;

import com.example.jparelation.entity.Student;
import com.example.jparelation.service.StdService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StdController
{
    StdService stdService;

    public StdController(StdService stdService)
    {
        this.stdService=stdService;
    }

    @PostMapping("/reg")
    public ResponseEntity<Student> registerStd(@RequestBody Student student)
    {
        Student savedStd = stdService.regStd(student);

        return ResponseEntity.ok(savedStd);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStdById(@PathVariable Long id)
    {
        Student student = stdService.getStudentById(id);

        return ResponseEntity.ok(student);
    }

    @PutMapping("/up/{id}")
    public ResponseEntity<Student> updateStd(@PathVariable Long id,@RequestBody Student student)
    {
        Student updatedStudent = stdService.updateStudent(id,student);

        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/del/{id}")
    public ResponseEntity<Void> delStd(@PathVariable Long id)
    {
        stdService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }



}
