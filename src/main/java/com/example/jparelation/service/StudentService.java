package com.example.jparelation.service;

import com.example.jparelation.entity.Profile;
import com.example.jparelation.entity.Student;
import com.example.jparelation.repo.ProfileRepo;
import com.example.jparelation.repo.StdRepo;
import org.springframework.stereotype.Service;

@Service
public class StudentService
{
    StdRepo stdRepo;
    ProfileRepo profileRepo;

    StudentService(StdRepo stdRepo,ProfileRepo profileRepo)
    {
        this.profileRepo=profileRepo;
        this.stdRepo=stdRepo;
    }


    public Student registerStudent(Student student)
    {

        Profile profile = student.getProfile();

        profile.setStudent(student);

       return stdRepo.save(student);


    }
}
