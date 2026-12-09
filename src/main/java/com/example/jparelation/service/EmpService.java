package com.example.jparelation.service;

import com.example.jparelation.entity.Department;
import com.example.jparelation.entity.Employee;
import com.example.jparelation.repo.EmpRepo;
import org.springframework.stereotype.Service;

@Service
public class EmpService
{
  EmpRepo empRepo;

  EmpService(EmpRepo empRepo)
  {
      this.empRepo=empRepo;
  }

  public Employee registerEmp(Employee employee)
  {
      Department department = employee.getDepartment();

      employee.setDepartment(department);

      empRepo.save(employee);

      return employee;
  }

}
