package com.example.jparelation.controller;


import com.example.jparelation.entity.Company;
import com.example.jparelation.entity.Emp;
import com.example.jparelation.service.EmpService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/emp")
public class EmpController
{
    EmpService empService;

    EmpController(EmpService empService)
    {
        this.empService=empService;
    }

    @PostMapping("/reg")
    public ResponseEntity<Company> registerCmp(@RequestBody Company company)
    {
      Company savedCmp = empService.registerCmp(company);

      return ResponseEntity.ok(savedCmp);
    }

    @GetMapping("/cmp")
    public ResponseEntity<List<Company>> getAllCmp()
    {
        List<Company> companies = empService.getAllCompany();

        return ResponseEntity.ok(companies);
    }

    @GetMapping("/cmp/{id}")
    public ResponseEntity<Optional<Company>> getCmpById(@PathVariable Long id)
    {
        return ResponseEntity.ok(empService.getCmpById(id));
    }

    @GetMapping("/emp/{id}")
    public ResponseEntity<Optional<Emp>> getEmpById(@PathVariable Long id)
    {
        return ResponseEntity.ok(empService.getEmpById(id));
    }

    @PostMapping("/addExe/{id}")
    public ResponseEntity<Emp> addExsisting(@PathVariable Long id,@RequestBody Emp emp)
    {
        return ResponseEntity.ok(empService.resgisterExistingCmp(id,emp));
    }

}
