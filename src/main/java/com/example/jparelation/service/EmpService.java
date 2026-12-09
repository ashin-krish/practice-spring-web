package com.example.jparelation.service;

import com.example.jparelation.entity.Department;
import com.example.jparelation.entity.Employee;
import com.example.jparelation.repo.DeptRepo;
import com.example.jparelation.repo.EmpRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService
{
  DeptRepo deptRepo;

  EmpService(DeptRepo deptRepo)
  {
      this.deptRepo=deptRepo;
  }

  public Department registerEmp(Department department)
  {

      List<Employee> employees = department.getEmployees();

      for(Employee employee : employees)
      {
        employee.setDepartment(department);
      }



  }

}
