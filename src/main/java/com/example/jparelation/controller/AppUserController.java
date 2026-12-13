package com.example.jparelation.controller;


import com.example.jparelation.dto.RegisterDto;
import com.example.jparelation.entity.AppUser;
import com.example.jparelation.service.AppUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppUserController
{
    AppUserService appUserService;

    AppUserController(AppUserService appUserService)
    {
        this.appUserService=appUserService;
     }

     @PostMapping("/reg")
    public ResponseEntity<AppUser> registerStudent(@RequestBody RegisterDto registerDto)
     {
         AppUser appUser = appUserService.registerAppUser(registerDto);

         return ResponseEntity.ok(appUser);
     }

}
