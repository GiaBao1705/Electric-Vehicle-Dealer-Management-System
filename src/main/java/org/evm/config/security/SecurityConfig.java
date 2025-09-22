package org.evm.config.security;

import lombok.RequiredArgsConstructor;
import org.evm.security.CookieValidationFilter;
import org.evm.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CookieValidationFilter cookieValidationFilter;
    private final JwtFilter jwtFilter;
    private final CorsConfig corsConfig;
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
                .cors(cors -> cors.configurationSource(corsConfig.corsConfigurationSource()))
                .authorizeHttpRequests(auth -> auth.requestMatchers(
                        "/auth/**",
                        "/swagger-ui/**",
                        "/swagger-ui.html",
                        "/v3/api-docs",
                        "/v3/api-docs/**",
                        "/api-docs",
                        "/api-docs/**",
                        "/actuator/health",
                        "/accounts/**"
                        ).permitAll()
                        .anyRequest().authenticated())
                .addFilterBefore(this.cookieValidationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterAfter(this.jwtFilter, CookieValidationFilter.class);
        return http.build();
    }
}
