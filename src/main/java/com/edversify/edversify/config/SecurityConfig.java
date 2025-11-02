package com.edversify.edversify.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Value("${app.security.mode:RESOURCE_SERVER}")
    private String mode;

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());

        if ("RESOURCE_SERVER".equalsIgnoreCase(mode)) {
            http.authorizeHttpRequests(reg -> reg
                            .requestMatchers("/swagger/**", "/v3/api-docs/**", "/actuator/health").permitAll()
                            .anyRequest().authenticated())
                    .oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
        } else {
            http.authorizeHttpRequests(reg -> reg.anyRequest().permitAll());
        }
        return http.build();
    }
}
