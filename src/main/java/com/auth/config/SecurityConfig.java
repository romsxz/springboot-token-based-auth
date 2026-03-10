package com.auth.config;

import com.auth.domain.entity.Permission;
import com.auth.domain.entity.Role;
import com.auth.security.CustomAccessDeniedHandler;
import com.auth.security.JwtAuthenticationEntryPoint;
import com.auth.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final CustomAccessDeniedHandler customAccessDeniedHandler;

    private static final String[] PUBLIC_URLS = {
            "/api/v1/auth/**",
            "/h2-console/**",
            "/actuator/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/v3/api-docs.yaml"
    };

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(PUBLIC_URLS).permitAll()

                        // Admin endpoints
                        .requestMatchers(HttpMethod.GET, "/api/v1/admin/**")
                                .hasAnyAuthority(Permission.ADMIN_READ.getPermission())
                        .requestMatchers(HttpMethod.POST, "/api/v1/admin/**")
                                .hasAnyAuthority(Permission.ADMIN_WRITE.getPermission())
                        .requestMatchers(HttpMethod.PUT, "/api/v1/admin/**")
                                .hasAnyAuthority(Permission.ADMIN_UPDATE.getPermission())
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/admin/**")
                                .hasAnyAuthority(Permission.ADMIN_DELETE.getPermission())

                        // Manager endpoints
                        .requestMatchers(HttpMethod.GET, "/api/v1/manager/**")
                                .hasAnyAuthority(Permission.MANAGER_READ.getPermission())
                        .requestMatchers(HttpMethod.POST, "/api/v1/manager/**")
                                .hasAnyAuthority(Permission.MANAGER_WRITE.getPermission())
                        .requestMatchers(HttpMethod.PUT, "/api/v1/manager/**")
                                .hasAnyAuthority(Permission.MANAGER_UPDATE.getPermission())
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/manager/**")
                                .hasAnyAuthority(Permission.MANAGER_DELETE.getPermission())

                        // User profile endpoints - accessible by all authenticated users
                        .requestMatchers("/api/v1/users/me").authenticated()
                        .requestMatchers("/api/v1/users/**").hasRole(Role.ADMIN.name())

                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(customAccessDeniedHandler)
                )
                .build();
    }
}
