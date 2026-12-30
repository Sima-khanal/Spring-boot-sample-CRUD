package com.example.CRUDSpringBootDemo.core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SecurityConfig - Spring Security configuration (HTTP Basic, all requests authenticated).
 *
 * @author seemakhanal608@gmail.com
 * @since Dec 16, 2026
 * @version 1.0.0
 */
@Configuration
public class SecurityConfig {

    /**
     * Defines the security filter chain: CSRF disabled, every request must be
     * authenticated, and HTTP Basic authentication is used.
     *
     * @param http the HttpSecurity builder
     * @return the configured security filter chain
     * @throws Exception if the security configuration fails
     */

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
