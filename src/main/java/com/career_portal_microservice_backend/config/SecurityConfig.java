package com.career_portal_microservice_backend.config;

import com.career_portal_microservice_backend.service.CustomUserDetailsService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.*;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.web.cors.CorsConfiguration;

import java.util.List;

@Configuration  // Marks this class as a configuration for Spring Boot
@EnableMethodSecurity
@Slf4j
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                return customUserDetailsService.loadUserByUsername(username);
            }
        }; // Replace with your own implementation
    }


    // Main security setup - defines what is allowed, protected and how login/logout works
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // Configure CORS to allow React app on localhost:3000 to talk to this backend
                .cors(cors -> cors
                        .configurationSource(request -> {
                            CorsConfiguration config = new CorsConfiguration();
                            config.setAllowedOrigins(List.of(
                                    "http://localhost:3000",
                                    "http://localhost:1234"));
                            config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                            config.setAllowedHeaders(List.of("*"));
                            config.setAllowCredentials(true);
                            return config;
                        })
                )

                // Disable CSRF protection (because we're using REST API + React)
                .csrf(csrf -> csrf.disable())

                // Define who can access what URLs
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**","/images/**", "/css/**", "/js/**").permitAll() // Anyone can access login and register pages
                        .requestMatchers("/admin/**").hasAuthority("ROLE_ADMIN") // Only ADMIN role can access /admin/**
                        .requestMatchers("/user/**").hasAuthority("ROLE_USER")   // Only USER role can access /user/**
                        .requestMatchers(HttpMethod.POST, "/employee/save").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/employee/update").permitAll()
                        .requestMatchers("/employee/**").permitAll()
                        .requestMatchers( "/circulars/**").permitAll()
                        .requestMatchers("/uploads/**").permitAll()
                        .requestMatchers("/address/**").permitAll()
                        .requestMatchers("/api/local/storage/**").permitAll()
                        .requestMatchers("/api/**").permitAll()
                        .requestMatchers("/").authenticated()
                        .anyRequest().authenticated() // All other requests need login
                )

                // modified 19.6.25
                // Configure form login (how login works)
                .formLogin(form -> form
                        .loginPage("/login")                         // For Thymeleaf
                        .loginProcessingUrl("/auth/login")           // For React, or we can use for both
                        .usernameParameter("username")
                        .passwordParameter("password")
                        .successHandler((request, response, authentication) -> {
                            String accept = request.getHeader("Accept");
                            boolean isJson = accept != null && accept.contains("application/json");

                            if (isJson) {
                                boolean isAdmin = authentication.getAuthorities().stream()
                                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
//                                String redirectUrl = isAdmin ? "/admin/dashboard" : "/user/dashboard";
                                String redirectUrl = isAdmin ? "/admin/dashboard" : "/createProfile";
                                log.info("Is Admin: "+isAdmin);
                                response.setContentType("application/json");
                                response.getWriter().write("{\"redirectUrl\":\"" + redirectUrl + "\"}");
                                response.getWriter().flush();
                            } else {
//                                authentication.getAuthorities().stream().forEach(a -> {
//                                    log.info("role: {}", a.getAuthority());
//                                });
                                boolean isAdmin = authentication.getAuthorities().stream()
                                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

                                if (isAdmin){
                                    response.sendRedirect("/"); // For Thymeleaf
                                }

                            }
                        })
                        .failureUrl("/login?error=true")
                        .permitAll()
                )

                // modified 19.6.25
                // Configure logout behavior
                .logout(logout -> logout
                        .logoutUrl("/auth/logout")
                        .logoutSuccessHandler((request, response, authentication) -> {
                            String acceptHeader = request.getHeader("Accept");

                            if (acceptHeader != null && acceptHeader.contains("application/json")) {
                                // logout React frontend
                                response.setStatus(HttpServletResponse.SC_OK); // React expects status only
                            } else {
                                // logout Thymeleaf frontend
                                response.sendRedirect("/login?logout=true"); // Redirect back to login page
                            }
                        })
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )


                // Define how sessions are managed (keep sessions if needed)
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                );

        return http.build(); // Build and return the security filter chain
    }


    // Create a password encoder bean to hash passwords safely
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Create AuthenticationManager bean to manage login authentication
    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService) {
        return new ProviderManager(List.of(new CustomAuthenticationProvider(userDetailsService, passwordEncoder())));
    }
}