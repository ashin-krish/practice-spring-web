package com.example.jparelation.service;

import com.example.jparelation.entity.Student;
import com.example.jparelation.exception.EmailAlreadyExistException;
import com.example.jparelation.exception.StudentNotFoundException;
import com.example.jparelation.repo.StdRepo;
import org.springframework.stereotype.Service;

import java.util.List;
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
            throw  new EmailAlreadyExistException("Email Already Exist");
        }

       return stdRepo.save(student);

    }

    public Student getStudentById(Long id)
    {
            Student student = stdRepo.findById(id).orElseThrow(() -> new StudentNotFoundException(" Student with Id : " + id + "Does not Exist"));

            return student;

    }

    public List<Student> getAllStudent()
    {
        return stdRepo.findAll();
    }


    public Student updateStudent(Long id,Student student)
    {
        Student existingStudent = stdRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student Does not Exist with Id " + id));

        existingStudent.setCourse(student.getCourse());
        existingStudent.setName(student.getName());

        return stdRepo.save(existingStudent);

    }

    public void deleteStudent(Long id)
    {
        Student student = stdRepo.findById(id).orElseThrow(() -> new StudentNotFoundException("Student does not Exist"));

        stdRepo.delete(student);
    }



}
