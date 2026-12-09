package com.example.jparelation.repo;

import com.example.jparelation.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Courses,Long> {
}
