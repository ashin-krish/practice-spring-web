package com.example.jparelation.service;


import com.example.jparelation.entity.AppUser;
import com.example.jparelation.repo.AppUserRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService
{
    AppUserRepo appUserRepo;

    MyUserDetailService(AppUserRepo appUserRepo)
    {
        this.appUserRepo=appUserRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {

        AppUser appUser = appUserRepo.findAppUserByUserName(username).orElseThrow(() ->
                new UsernameNotFoundException("Np User Exist"));

        return User.withUsername(appUser.getUserName())
                .password(appUser.getPassword())
                .roles(appUser.getRole())
                .build();
    }

}
