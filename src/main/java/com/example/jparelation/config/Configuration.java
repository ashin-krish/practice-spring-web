package com.example.jparelation.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@org.springframework.context.annotation.Configuration
@EnableWebSecurity
public class Configuration
{
    @Bean
    public SecurityFilterChain securityConfig(HttpSecurity security)
    {
        return security.authorizeHttpRequests(auth -> auth.requestMatchers("/login").authenticated()
                        .requestMatchers("/home").authenticated())
                .formLogin(form -> form.permitAll()
                        .defaultSuccessUrl("/home",true))

                .build();
    }
}
