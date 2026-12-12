package com.example.jparelation.service;

import com.example.jparelation.entity.AppUser;
import com.example.jparelation.repo.AppUserRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetails implements UserDetailsService
{
    AppUserRepo appUserRepo;

    MyUserDetails(AppUserRepo appUserRepo)
    {
        this.appUserRepo=appUserRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
        AppUser appUser = appUserRepo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(" No User Exist "));

        return User.withUsername(appUser.getUsername())
                .password(appUser.getPassword())
                .roles(appUser.getRole())
                .build();

    }
}
