package com.example.jparelation.controller;


import com.example.jparelation.entity.Employee;
import com.example.jparelation.service.EmpService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/emp")
public class EmpController
{

    EmpService empService;

    EmpController(EmpService empService)
    {
        this.empService=empService;
    }

    @PostMapping
    public ResponseEntity<Employee> registerEmp(@RequestBody Employee employee)
    {
        empService.registerEmp(employee);

        return ResponseEntity.ok(employee);
    }

}
