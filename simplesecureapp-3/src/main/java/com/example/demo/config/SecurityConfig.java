package com.example.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // USER
    @Value("${uName}")
    private String userName;

    @Value("${uRole}")
    private String userRole;

    @Value("${uPassword}")
    private String userPassword;

    // ADMIN
    @Value("${aName}")
    private String adminName;

    @Value("${aRole}")
    private String adminRole;

    @Value("${aPassword}")
    private String adminPassword;

    // SUPER ADMIN
    @Value("${saName}")
    private String superAdminName;

    @Value("${saRole}")
    private String superAdminRole;

    @Value("${saPassword}")
    private String superAdminPassword;

    // In-memory users
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {

        UserDetails user = User.withUsername(userName)
                .password("{noop}" + userPassword)
                .roles(userRole)
                .build();

        UserDetails admin = User.withUsername(adminName)
                .password("{noop}" + adminPassword)
                .roles(adminRole)
                .build();

        UserDetails superAdmin = User.withUsername(superAdminName)
                .password("{noop}" + superAdminPassword)
                .roles(superAdminRole)
                .build();

        return new InMemoryUserDetailsManager(user, admin, superAdmin);
    }

    // Authorization rules
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/pub").hasRole("USER")
                .requestMatchers("/api/admin").hasRole("ADMIN")
                .requestMatchers("/api/superadmin").hasRole("SUPERADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults());

        return http.build();
    }
}