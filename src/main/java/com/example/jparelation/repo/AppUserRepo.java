package com.example.jparelation.repo;

import com.example.jparelation.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepo extends JpaRepository<AppUser,Long> 
{
    Optional<AppUser> findAppUserByUserName(String userName);
}
