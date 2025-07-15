package com.patls.emrpt.security;


import com.patls.emrpt.entities.Employee;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtTokenProvider {
    private final EmployeeUserDetailsService userDetailsService;
    private final SecretKey secretKey;
    private final long validityInMilliseconds;

    public JwtTokenProvider(
            EmployeeUserDetailsService userDetailsService,
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration-ms}") long validityInMilliseconds) {
        this.userDetailsService = userDetailsService;
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
        this.validityInMilliseconds = validityInMilliseconds;
    }

    /**
     * Generate a JWT token containing username and issued/expiration dates.
     */
    public String generateToken(Authentication authentication) {
        Employee employee = (Employee) authentication.getPrincipal();
        String username = ((UserDetails) authentication.getPrincipal()).getUsername();
        Date now = new Date();
        Date expiry = new Date(now.getTime() + validityInMilliseconds);
        System.out.println("  in JwtTokenProvider, running generateToken(Authentication authentication) ");
        return Jwts.builder()
                .setSubject(username)
                .claim("firstName", employee.getFirstName())
                .claim("lastName",  employee.getLastName())
                .claim("Role",  employee.getRole().getName())
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(secretKey, SignatureAlgorithm.HS512)
                .compact();
    }

    /**
     * Validate the JWT token (signature and expiration).
     */
    public boolean validateToken(String token) {
        try {
            System.out.println("  in JwtTokenProvider,  Validating token ");
            //System.out.println("  in JwtTokenProvider,  Validating token");
            Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            System.out.println("  in JwtTokenProvider,  Validated the JWT token (signature and expiration).");
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            // Invalid token
            return false;
        }
    }

    /**
     * Returns the number of seconds until the given token expires.
     */
    public long getExpiryDuration(String token) {


        Date expiration = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        long now = System.currentTimeMillis();
        return (expiration.getTime() - now) / 1000;
    }

    /**
     * Extract username (subject) from the token.
     */
    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
        System.out.println("  in JwtTokenProvider, getUsernameFromToken(String token) to get claims.getSubject() .");
        return claims.getSubject();
    }

    /**
     * Extracts username from token, loads UserDetails,
     * and wraps them in an Authentication object.
     */
    public Authentication getAuthentication(String token) {
        String username = getUsernameFromToken(token);
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        System.out.println(" * Extracts username from token getUsernameFromToken(token), loads UserDetails,\n" +
                "     * and wrapping them in an Authentication object.");
        return new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
//                userDetails.getPassword(),
                userDetails.getAuthorities()
        );
    }
}

