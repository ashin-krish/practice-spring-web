package com.example.jparelation.repo;

import com.example.jparelation.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StdRepo extends JpaRepository<Student,Long>
{
    public Student findByEmail(String email);

}
