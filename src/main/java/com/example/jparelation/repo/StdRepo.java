package com.example.jparelation.repo;

import com.example.jparelation.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StdRepo extends JpaRepository<Student,Long>
{
    public Optional<Student> findByEmail(String email);

}
