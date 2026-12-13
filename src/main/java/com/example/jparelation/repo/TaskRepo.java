package com.example.jparelation.repo;

import com.example.jparelation.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepo extends JpaRepository<Task,Long>
{
    List<Task> findUserById(Long id);
}
