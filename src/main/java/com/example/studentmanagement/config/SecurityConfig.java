package com.example.studentmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Password Encoder (BCrypt)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // In-Memory Users with Roles (USER & ADMIN)
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails user = User.withUsername("user")
                .password(encoder.encode("userpass"))
                .roles("USER")  // Role: USER
                .build();

        UserDetails admin = User.withUsername("admin")
                .password(encoder.encode("adminpass"))
                .roles("ADMIN")  // Role: ADMIN
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    // Security Filter Chain (Role-based Access Control)
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // Protect admin routes
                .requestMatchers("/admin/**").hasRole("ADMIN")  // Only ADMIN can access "/admin/**"
                
                // Allow both USER and ADMIN for students routes
                .requestMatchers("/students/**").hasAnyRole("USER", "ADMIN")  // USER & ADMIN can access "/students/**"
                .requestMatchers("DELETE", "/students/**").hasRole("ADMIN")  // Only ADMIN can DELETE students

                // Any other request must be authenticated
                .anyRequest().authenticated()
            )
            .httpBasic(basic->{});  // Basic authentication enabled here
        return http.build();
    }
}
