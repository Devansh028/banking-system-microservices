package com.devansh.banking.apigateway.security;

import com.devansh.banking.apigateway.filter.JwtAuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        return http
                // Disable CSRF (stateless REST APIs)
                .csrf(ServerHttpSecurity.CsrfSpec::disable)

                // Authorization rules
                .authorizeExchange(exchange -> exchange
                        // Public endpoints
                        .pathMatchers(
                                "/accounts/**",
                                "/transactions/**",
                                "/auth/**",
                                "/eureka/**"
                        ).permitAll()

                        // Everything else needs JWT
                        .anyExchange().authenticated()
                )

                // Add JWT filter at correct position
                .addFilterAt(jwtAuthFilter, SecurityWebFiltersOrder.AUTHENTICATION)

                .build();
    }
}
