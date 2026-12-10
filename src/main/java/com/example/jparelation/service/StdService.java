package com.example.jparelation.service;

import com.example.jparelation.entity.Student;
import com.example.jparelation.exception.EmailAlreadyExistException;
import com.example.jparelation.repo.StdRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;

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
        Optional<Student> existingStudent = stdRepo.findByEmail(student.getEmail());

        if(existingStudent.isPresent())
        {
            throw new EmailAlreadyExistException("Email : " + student.getEmail() + " Already Exist ");
        }

        stdRepo.save(student);

    }

}
