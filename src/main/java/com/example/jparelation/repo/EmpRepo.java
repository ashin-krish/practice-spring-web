package com.example.jparelation.repo;

import com.example.jparelation.entity.Emp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpRepo extends JpaRepository<Emp,Long> {
}
