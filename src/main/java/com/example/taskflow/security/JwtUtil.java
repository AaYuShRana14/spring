package com.example.taskflow.security;

import com.example.taskflow.entity.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final Key key;
    private final long EXPIRATION;

    public JwtUtil(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expiration
    ) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.EXPIRATION = expiration;
    }

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // ✅ extract username/email
    public String extractEmail(String token) {
        return parseToken(token).getBody().getSubject();
    }

    // ✅ check expiration
    public boolean isTokenExpired(String token) {
        return parseToken(token)
                .getBody()
                .getExpiration()
                .before(new Date());
    }

    // ✅ MAIN validation method (THIS is what you use)
    public boolean isTokenValid(String token, User userDetails) {
        try {
            String email = extractEmail(token);
//            return email.equals(userDetails.getUsername())
//                    && !isTokenExpired(token);
            return !isTokenExpired(token);
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    // ✅ parse & verify signature
    private Jws<Claims> parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }
}
