package com.example.jparelation.controller;


import com.example.jparelation.dto.RegisterDto;
import com.example.jparelation.dto.RegisterResponseDto;
import com.example.jparelation.entity.AppUser;
import com.example.jparelation.service.AppUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
public class AppUserController
{
    AppUserService appUserService;

    AppUserController(AppUserService appUserService)
    {
        this.appUserService=appUserService;
     }

     @PostMapping("/reg")
    public ResponseEntity<RegisterResponseDto> registerStudent(@RequestBody RegisterDto registerDto)
     {
         RegisterResponseDto registeredUser = appUserService.registerAppUser(registerDto);

         return ResponseEntity.ok(registeredUser);

     }

     @GetMapping("/home")
    public String home()
     {
         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

         return "Welcome : " + authentication.getName();
     }

}
