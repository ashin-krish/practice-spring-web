package com.example.jparelation.config;

import com.example.jparelation.security.JwtAuthenticationSuccessHandler;
import com.example.jparelation.security.jwtAuthenticationFilter;
import com.example.jparelation.service.MyUserDetailService;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class MyConfiguration
{
    MyUserDetailService myUserDetailService;
    private final JwtAuthenticationSuccessHandler jwtAuthenticationSuccessHandler;
    private final jwtAuthenticationFilter jwtAuthenticationFilter;

    MyConfiguration(MyUserDetailService myUserDetailService,JwtAuthenticationSuccessHandler jwtAuthenticationSuccessHandler,jwtAuthenticationFilter jwtAuthenticationFilter)
    {
        this.myUserDetailService=myUserDetailService;
        this.jwtAuthenticationSuccessHandler=jwtAuthenticationSuccessHandler;
        this.jwtAuthenticationFilter=jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)
    {
        return httpSecurity.
                csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/reg","/error","/h2-console/**").permitAll()
                                .anyRequest().authenticated())
                .formLogin(form ->
                       form.successHandler(jwtAuthenticationSuccessHandler).permitAll()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .headers(header -> header.frameOptions(frame->frame.disable()))
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public FilterRegistrationBean<jwtAuthenticationFilter> jwtFilterRegistration(
            jwtAuthenticationFilter filter) {

        FilterRegistrationBean<jwtAuthenticationFilter> registration =
                new FilterRegistrationBean<>(filter);

        registration.setEnabled(false);

        return registration;
    }

}


