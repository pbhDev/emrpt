
package com.patls.emrpt.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.core.context.SecurityContextHolder;

import java.io.Console;
import java.io.IOException;

@RequiredArgsConstructor
@Configuration
public class JwtTokenFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain)
            throws ServletException, IOException {
            System.out.println("in JwtTokenFilter, got hearder value from request.getHeader with key : Authorization" );
        // 1) Skip the filter for login/logout endpoints
//          String path = request.getServletPath();
//        if (path.startsWith("/login") ||path.startsWith("/api/auth/login") || path.startsWith("/api/employees")) {
//            filterChain.doFilter(request, response);
//            return;
//        }


            // 2) Try to resolve token from Authorization header
            String header = request.getHeader("Authorization");
         //System.out.println("Authorization Header value: "+ header);
            if (header != null && header.startsWith("Bearer ")) {
                String token = header.substring(7);
                // 3) Validate and set Authentication
                if (jwtTokenProvider.validateToken(token)) {
                    var auth = jwtTokenProvider.getAuthentication(token);
                    SecurityContextHolder.getContext().setAuthentication(auth);
//                    auth.setAuthenticated(true);
                }else{
                    System.out.println("TOKEN NOT VALID");
                }
            }

            // 4) Continue the filter chain
            filterChain.doFilter(request, response);
        System.out.println("Continued the filter chain");
    }
}
