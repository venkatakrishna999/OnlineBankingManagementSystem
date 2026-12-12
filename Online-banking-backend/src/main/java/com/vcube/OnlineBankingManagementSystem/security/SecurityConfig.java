```java
package com.vcube.OnlineBankingManagementSystem.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {})
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth

                // Allow React frontend static files
                .requestMatchers(
                    "/",
                    "/index.html",
                    "/favicon.svg",
                    "/icons.svg",
                    "/assets/**"
                ).permitAll()

                // Allow OPTIONS requests
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                // Public authentication APIs
                .requestMatchers(
                    "/api/auth/register",
                    "/api/auth/login"
                ).permitAll()

                // Admin APIs
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .requestMatchers("/api/loans/admin/**").hasRole("ADMIN")

                // Customer APIs
                .requestMatchers("/api/accounts/**").hasRole("CUSTOMER")
                .requestMatchers("/api/deposits/**").hasRole("CUSTOMER")
                .requestMatchers("/api/withdrawals/**").hasRole("CUSTOMER")
                .requestMatchers("/api/transfers/**").hasRole("CUSTOMER")
                .requestMatchers("/api/transactions/**").hasRole("CUSTOMER")
                .requestMatchers("/api/notifications/**").hasRole("CUSTOMER")

                .requestMatchers(
                    "/api/loans/apply",
                    "/api/loans/my-loans"
                ).hasRole("CUSTOMER")

                // Profile APIs
                .requestMatchers("/api/users/profile")
                    .hasAnyRole("CUSTOMER", "ADMIN")

                .requestMatchers("/api/customer/**").hasRole("CUSTOMER")

                // All remaining requests require authentication
                .anyRequest().authenticated()
            )
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
```
