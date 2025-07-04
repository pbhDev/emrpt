package com.patls.emrpt.config;

//JWT AUTH
//JWT-based SecurityConfig that:
//Disables CSRF (REST API)
//Uses stateless sessions
//Permits /api/auth/** (user login and token-refresh endpoints)
//Secures everything else
//injects a custom JwtTokenFilter to validate the Authorization: Bearer … header on each request

import com.patls.emrpt.repositories.EmployeeRepository;
import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.security.JwtTokenFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationManagerResolver;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final EmployeeRepository employeeRepo;
    private final JwtTokenFilter jwtTokenFilter;

    public SecurityConfig(EmployeeRepository employeeRepo,
                          JwtTokenFilter jwtTokenFilter) {
        this.employeeRepo = employeeRepo;
        this.jwtTokenFilter = jwtTokenFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            Employee e = employeeRepo.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));
            return User.builder()
                    .username(e.getUsername())
                    .password(e.getPasswordHash())
                    .roles(e.getRole().getName().name())
                    .build();
        };
    }

    /**
     * Expose the AuthenticationManager that Spring Boot has already built for us,
     * using the AuthenticationConfiguration.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig)
            throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // disable CSRF since we use tokens
                .csrf(AbstractHttpConfigurer::disable)
                // make session stateless; no HttpSession will be used by Spring Security
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // define URL rules
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .anyRequest().authenticated()
                )
                // inject our JWT filter before the built-in UsernamePasswordAuthenticationFilter
                .addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}



