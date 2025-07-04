package com.patls.emrptbackend.security;

import com.patls.emrptbackend.dto.AuthRequest;
import com.patls.emrptbackend.dto.AuthResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final TokenBlacklistService blacklist;


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        /*

        Spring will automatically route any AuthenticationException (or its subclasses)
        thrown during authenticate(...) to the AuthExceptionHandler methods,
        which then produce the custom 401 responses.
        AuthenticationException is in com.patls.emrptbackend.exceptions.authExceptionHandler.java;
         */

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token = jwtTokenProvider.generateToken(auth);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            long ttl = jwtTokenProvider.getExpiryDuration(token);
            if (ttl > 0) {
                blacklist.blacklist(token, ttl);
            }
        }
        return ResponseEntity.noContent().build();
    }
}

