package com.example.jparelation.controller;

import com.example.jparelation.config.Configuration;
import com.example.jparelation.entity.AppUser;
import com.example.jparelation.repo.AppUserRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Demo
{
    AppUserRepo appUserRepo;
            Configuration configuration;


            Demo(AppUserRepo appUserRepo,Configuration configuration)
            {
                this.appUserRepo=appUserRepo;
                this.configuration=configuration;
            }

            PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @GetMapping("/home")
    public String getMessage()
    {
        return "welcome to home";
    }

    @PostMapping("/register")
    public AppUser appUser(@RequestBody AppUser appUser)
    {
        appUser.setPassword(passwordEncoder.encode(appUser.getPassword()));
        appUserRepo.save(appUser);

        return appUser;

    }

    @GetMapping("/user")
    public String userName()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return authentication.getName();
    }

    @GetMapping("session-create")
    public String createSession(HttpSession httpSession)
    {
        httpSession.setAttribute("username","ashin");

        return "Session Created";
    }

    @GetMapping("get-session")
    public String getSession(HttpSession session)
    {
        return (String) session.getAttribute("username");
    }


}
