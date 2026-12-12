package com.example.jparelation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Demo
{
    @GetMapping("/home")
    public String getMessage()
    {
        return "welcome to home";
    }
}
