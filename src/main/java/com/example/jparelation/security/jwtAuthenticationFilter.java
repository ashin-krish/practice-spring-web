package com.example.jparelation.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class jwtAuthenticationFilter extends OncePerRequestFilter {

    UserDetailsService userDetailsService;
    JwtService jwtService;

    jwtAuthenticationFilter(UserDetailsService userDetailsService,JwtService jwtService)
    {

        this.userDetailsService=userDetailsService;
        this.jwtService=jwtService;

    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException
    {

    }
}
