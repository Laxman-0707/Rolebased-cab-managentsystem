package com.example.projectk.util;


import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;





@Component
public class JwtUtil {

    private static final String SECRET = "thisisaverylongsecretkeyformyjwtandmustbeatleast32chars";

     private final SecretKey key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(
            java.util.Base64.getEncoder().encodeToString(SECRET.getBytes())
    ));


    public String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000)) // 1 hour
                .signWith(this.key)
                .compact();
    }

    public Claims extractClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(this.key).build().parseClaimsJws(token).getBody();
    }

    public String getEmailFromToken(String token) {
        return this.extractClaims(token).getSubject();
    }

    public String getRoleFromToken(String token) {
        return (String) this.extractClaims(token).get("role");
    }

    public boolean isTokenValid(String token) {
        try {
            this.extractClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}

