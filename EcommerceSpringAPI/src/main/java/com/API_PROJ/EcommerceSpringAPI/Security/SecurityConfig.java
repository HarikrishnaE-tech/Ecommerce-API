package com.API_PROJ.EcommerceSpringAPI.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.API_PROJ.EcommerceSpringAPI.Service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity // need to check why it is used
@EnableMethodSecurity(prePostEnabled = true) // need to check why it is used
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        // 👇 Public endpoints
                        .requestMatchers("/auth/**").permitAll()

                        // 👇 Admin-only access
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // 👇 Customer-only access
                        .requestMatchers("/customer/**").hasRole("CUSTOMER")

                        // 👇 Everyone with valid token
                        .anyRequest().authenticated()
                )
                // Add JWT filter before default UsernamePasswordAuthenticationFilter
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // 👇 AuthenticationManager Bean (required for login)
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
