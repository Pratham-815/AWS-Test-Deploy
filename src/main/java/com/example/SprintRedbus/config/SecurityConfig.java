package com.example.SprintRedbus.config;

import com.example.SprintRedbus.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                        // ADMIN only
                        .requestMatchers("/buses/add").hasRole("ADMIN")
                        .requestMatchers("/bookings/all").hasRole("ADMIN")

                        // USER or ADMIN
                        .requestMatchers("/bookings/**").hasAnyRole("USER", "ADMIN")

                        // everything else
                        .anyRequest().permitAll()
                )
                .userDetailsService(userDetailsService)
                .httpBasic(basic -> {}); // updated syntax

        return http.build();
    }
}