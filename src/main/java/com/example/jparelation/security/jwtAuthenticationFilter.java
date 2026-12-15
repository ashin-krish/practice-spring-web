package com.example.jparelation.security;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class jwtAuthenticationFilter extends OncePerRequestFilter {

    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    public jwtAuthenticationFilter(UserDetailsService userDetailsService, JwtService jwtService) {

        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // 1. Extract JWT from cookie
        String token = null;



        Cookie[] cookies = request.getCookies();



        if (cookies != null) {
            for (Cookie cookie : cookies) {

                if (cookie.getName().equals("jwt")) {
                    token = cookie.getValue();
                    break;
                }
            }
        }

        System.out.println("JWT Token: " + token);

        // 2. If JWT is not present, continue the filter chain
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        try {

            // 3. Extract username from JWT
            String username = jwtService.extractUserName(token);

            System.out.println("Username from JWT: " + username);

            // 4. Load user details
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // 5. Validate JWT
            if (jwtService.isTokenValid(token, userDetails.getUsername())) {

                System.out.println("JWT is valid");

                // 6. Create Authentication object
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // 7. Store authentication in SecurityContext
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }

        } catch (JwtException | IllegalArgumentException e) {

            SecurityContextHolder.clearContext();

        }

        // 8. Continue filter chain
        filterChain.doFilter(request, response);
    }
}