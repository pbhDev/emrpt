package com.patls.emrpt.controllers;

import com.patls.emrpt.dto.AuthRequest;
import com.patls.emrpt.dto.AuthResponse;
import com.patls.emrpt.security.JwtTokenProvider;
import com.patls.emrpt.security.TokenBlacklistService;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final TokenBlacklistService blacklist;


    @PostMapping("/login")
    @PermitAll
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        if(authManager != null){System.out.println("in AuthController, /api/auth/login is being called for username = "+request.getUsername() );}
        try {
            Authentication auth = Objects.requireNonNull(authManager).authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );
            // auth.setAuthenticated(true); not needed in new version
            String token = jwtTokenProvider.generateToken(auth);
            System.out.println(" Authentication OK \n Token generated. \n returning a ResponseEntity.ok(new AuthResponse(token))" );
            return ResponseEntity.ok(new AuthResponse(token));

        } catch (AuthenticationException ex) {
            // This is a bad credentials, disabled, locked, etc.//
            throw ex;  // will be handled by your AuthExceptionHandler

        } catch (Exception ex) {
            // This will catch things like NullPointer, InvalidKey, etc.
            throw new InternalAuthenticationServiceException("Internal error during authentication", ex);
        }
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

