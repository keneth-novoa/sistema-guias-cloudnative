package com.duoc.sistemaguias.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Configuration
@Profile("!azure")
public class DemoSecurityConfig {

    @Bean
    public SecurityFilterChain demoSecurityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .addFilterBefore(new DemoRoleFilter(), UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("GET", "/api/guias/*/download").hasAnyRole("DESCARGA_GUIAS", "ADMIN_GUIAS")
                        .requestMatchers("POST", "/api/guias/**").hasRole("ADMIN_GUIAS")
                        .requestMatchers("PUT", "/api/guias/**").hasRole("ADMIN_GUIAS")
                        .requestMatchers("DELETE", "/api/guias/**").hasRole("ADMIN_GUIAS")
                        .requestMatchers("GET", "/api/guias/consulta").hasRole("ADMIN_GUIAS")
                        .anyRequest().authenticated()
                );
        return http.build();
    }

    static class DemoRoleFilter extends OncePerRequestFilter {
        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
                throws ServletException, IOException {
            String role = request.getHeader("X-Role");
            if (role != null && !role.isBlank()) {
                String normalized = role.startsWith("ROLE_") ? role : "ROLE_" + role;
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                        "usuario-demo",
                        null,
                        List.of(new SimpleGrantedAuthority(normalized))
                );
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
            filterChain.doFilter(request, response);
        }
    }
}
