package com.example.backend.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;
@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.expiration}")
    private long expiration;
    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    // Generate JWT token after login
    public String generateToken(Long userId, String email) {
        return Jwts.builder()
                .subject(email)
                .claim("userId", userId)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getKey())
                .compact();
    }
    // Extract email from token
    public String extractEmail(String token) {
        return getClaims(token).getSubject();
    }
    // Extract user ID from token
    public Long extractUserId(String token) {
        return getClaims(token).get("userId", Long.class);
    }
// Check token is valid and not expired
public boolean isTokenValid(String token) {
    try {
        getClaims(token);
        return true;
    } catch (JwtException e) {
        return false;
    }
}
    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}