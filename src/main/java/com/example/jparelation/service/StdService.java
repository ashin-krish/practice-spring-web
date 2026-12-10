package com.example.jparelation.service;

import com.example.jparelation.entity.Student;
import com.example.jparelation.repo.StdRepo;
import org.springframework.stereotype.Service;

@Service
public class StdService
{

    StdRepo stdRepo;

    StdService(StdRepo stdRepo)
    {
        this.stdRepo=stdRepo;
    }


    public Student regStd(Student student)
    {
        Student existingStudent = stdRepo.fin
    }

}
