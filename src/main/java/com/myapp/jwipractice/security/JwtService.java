package com.myapp.jwipractice.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${app.jwt.secret}")                                   // Line 16
    private String secretKey;

    @Value("${app.jwt.expiration}")                               // Line 19
    private long expiration;

    // ── Generate Token ────────────────────────────────────────

    public String generateToken(UserDetails userDetails) {        // Line 24
        return Jwts.builder()                                     // Line 25
                .subject(userDetails.getUsername())               // Line 26
                .issuedAt(new Date())                             // Line 27
                .expiration(new Date(System.currentTimeMillis()   // Line 28
                        + expiration))
                .signWith(getSigningKey())                        // Line 30
                .compact();                                       // Line 31
    }

//     token validation

    public boolean isTokenValid(String token,                     // Line 35
                                UserDetails userDetails) {
        String username = extractUsername(token);                 // Line 37
        return username.equals(userDetails.getUsername())         // Line 38
                && !isTokenExpired(token);                        // Line 39
    }

    // ── Extract Username from Token ───────────────────────────

    public String extractUsername(String token) {                 // Line 43
        return extractClaim(token, Claims::getSubject);           // Line 44
    }

    // ── Private Helper Methods ────────────────────────────────

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private <T> T extractClaim(String token,                      // Line 54
                               Function<Claims, T> claimsResolver) {
        Claims claims = Jwts.parser()                             // Line 56
                .verifyWith(getSigningKey())                      // Line 57
                .build()
                .parseSignedClaims(token)                         // Line 59
                .getPayload();                                    // Line 60
        return claimsResolver.apply(claims);                      // Line 61
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }
}
