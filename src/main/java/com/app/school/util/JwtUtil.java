package com.app.school.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRET_KEY = "JHJKFDSHPAWANKUSHWAHARVINDKUSHWAHFHKJHFK";

    private static final Key KEY = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

   private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public String generateToken(String username) {
        return Jwts.builder().subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
                .signWith(KEY)
                .compact();
    }

    public Boolean validateToken(String token, String username) {
        return (extractUsername(token).equals(username) && !isTokenExpired(token));
    }

    public SecretKey getSecretKey() {
        return (SecretKey) KEY;

    }

    public String getTokenPrefix() {
        return "Bearer ";
    }

    public String getHeaderString() {
        return "Authorization";
    }

    public String getToken(String token) {
        if (token != null && token.startsWith(getTokenPrefix())) {
            return token.substring(getTokenPrefix().length());
        }
        return null;
    }

    public Boolean isTokenValid(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }
        String username = extractUsername(token);
        return username != null && !username.isEmpty() && !isTokenExpired(token);

    }

    public Boolean isTokenValid(String token, String username) {
        if (token == null || token.isEmpty()) {
            return false;
        }
        return validateToken(token, username);
    }

    public String getTokenFromHeader(String header) {
        if (header != null && header.startsWith(getTokenPrefix())) {
            return header.substring(getTokenPrefix().length());
        }
        return null;
    }

}
