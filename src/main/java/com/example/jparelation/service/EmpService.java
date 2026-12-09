package com.example.jparelation.service;

import com.example.jparelation.entity.Company;
import com.example.jparelation.entity.Emp;
import com.example.jparelation.repo.CompanyRepo;
import com.example.jparelation.repo.EmpRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpService
{
    CompanyRepo companyRepo;

    EmpRepo empRepo;

    EmpService(CompanyRepo companyRepo,EmpRepo empRepo)
    {
        this.companyRepo=companyRepo;
        this.empRepo=empRepo;
    }

    public Company registerCmp(Company company)
    {
        List<Emp> empList = company.getEmployees();

        for (Emp list : empList)
        {
            list.setCompany(company);
        }

        return companyRepo.save(company);
    }

        public List<Company> getAllCompany()
        {
            return companyRepo.findAll();
        }

        public Optional<Company> getCmpById(Long id)
        {
            return companyRepo.findById(id);
        }

        public  Optional<Emp> getEmpById(Long id)
        {
          return empRepo.findById(id);
        }

        public Emp resgisterExistingCmp(Long id,Emp emp)
        {
            Optional<Company> company = companyRepo.findById(id);

            if(company.isPresent())
            {
                company.get().getEmployees().add(emp);

                emp.setCompany(company.get());

              return empRepo.save(emp);
            }
            return null;
        }

}
