package com.example.jparelation.repo;

import com.example.jparelation.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepo extends JpaRepository<AppUser,Long> 
{
    AppUser findByUsername(String username);
}
