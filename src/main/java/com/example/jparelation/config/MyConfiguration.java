package com.example.jparelation.config;

import com.example.jparelation.security.JwtAuthenticationSuccessHandler;
import com.example.jparelation.service.MyUserDetailService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class MyConfiguration
{
    MyUserDetailService myUserDetailService;
    private final JwtAuthenticationSuccessHandler jwtAuthenticationSuccessHandler;

    MyConfiguration(MyUserDetailService myUserDetailService,JwtAuthenticationSuccessHandler jwtAuthenticationSuccessHandler)
    {
        this.myUserDetailService=myUserDetailService;
        this.jwtAuthenticationSuccessHandler=jwtAuthenticationSuccessHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)
    {
        return httpSecurity.
                csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/reg","/error").permitAll()
                                .anyRequest().authenticated())
                .formLogin(form ->
                        form.defaultSuccessUrl("/home",true)
                                .permitAll())
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

}
