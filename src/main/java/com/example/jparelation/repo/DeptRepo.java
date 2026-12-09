package com.example.jparelation.repo;

import com.example.jparelation.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeptRepo extends JpaRepository<Department,Long> {
}
