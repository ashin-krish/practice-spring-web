package com.example.jparelation.service;


import com.example.jparelation.entity.Courses;
import com.example.jparelation.entity.Student;
import com.example.jparelation.repo.CourseRepo;
import com.example.jparelation.repo.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StdService
{
    StudentRepo studentRepo;
    CourseRepo courseRepo;


    StdService(StudentRepo studentRepo, CourseRepo courseRepo)
    {
        this.studentRepo=studentRepo;
        this.courseRepo=courseRepo;
    }

    public Student regStd(Student student)
    {
         return studentRepo.save(student);
    }

    public Courses regCourse(Courses courses)
    {
        return courseRepo.save(courses);
    }

    public Student regExistingCourse(Long courseId,Long stdId)
    {
        Optional<Courses> courses = courseRepo.findById(courseId);
        Optional<Student> student = studentRepo.findById(stdId);

        courses.get().getStudents().add(student.get());
        student.get().getCoursesList().add(courses.get());

       return studentRepo.save(student.get());


    }

    public List<Student> studWithCourse(Long courseId)
    {
        Optional<Courses> courses = courseRepo.findById(courseId);

        List<Student> studentList = courses.get().getStudents();

        return studentList;
    }

    public List<Courses> courseWithStd(Long stdId)
    {
        Optional<Student> student = studentRepo.findById(stdId);

        List<Courses> coursesList = student.get().getCoursesList();

        return coursesList;
    }

    public List<Student> getAllStudent()
    {
        return studentRepo.findAll();
    }

}
