package com.patls.emrpt.security;

import com.patls.emrpt.security.EmployeeUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtTokenFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;
    private final TokenBlacklistService blacklist;
    private final EmployeeUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        // 1. Get authorization header and validate
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. Extract token
        String token = header.substring(7);

            // 3. Validate token
         if (token != null && jwtTokenProvider.validateToken(token) &&
                 !blacklist.isBlacklisted(token)){
             // 4. Get username from token
             String username = jwtTokenProvider.getUsernameFromToken(token);

             // 5. Load user details
             UserDetails userDetails = userDetailsService.loadUserByUsername(username);

             // 6. Create authentication object
             UsernamePasswordAuthenticationToken authentication =
                     new UsernamePasswordAuthenticationToken(
                             userDetails,
                             null,
                             userDetails.getAuthorities()
                     );
             authentication.setDetails(
                     new WebAuthenticationDetailsSource().buildDetails(request)
             );

             // 7. Set the authentication in the context
             SecurityContextHolder.getContext().setAuthentication(authentication);
        }


        // 8. Continue filter chain
        filterChain.doFilter(request, response);
    }
}
