package com.example.jparelation.service;


import com.example.jparelation.dto.RegisterDto;
import com.example.jparelation.dto.RegisterResponseDto;
import com.example.jparelation.entity.AppUser;
import com.example.jparelation.repo.AppUserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AppUserService
{
    private final PasswordEncoder passwordEncoder;
    AppUserRepo appUserRepo;

    AppUserService(AppUserRepo appUserRepo, PasswordEncoder passwordEncoder)
    {
        this.appUserRepo=appUserRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public RegisterResponseDto registerAppUser(RegisterDto registerDto)
    {
        Optional<AppUser> existingAppUser = appUserRepo.findAppUserByUserName(registerDto.getUserName());

        if(existingAppUser.isPresent())
        {
           throw new RuntimeException("User Already Exist");
        }

        AppUser appUser = new AppUser();

        appUser.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        appUser.setUserName(registerDto.getUserName());
        appUser.setRole(registerDto.getRole());
        appUserRepo.save(appUser);

        RegisterResponseDto responseDto = new RegisterResponseDto();

        responseDto.setId(appUser.getId());
        responseDto.setUserName(appUser.getUserName());
        responseDto.setRole(appUser.getRole());

        return responseDto;

    }


}
