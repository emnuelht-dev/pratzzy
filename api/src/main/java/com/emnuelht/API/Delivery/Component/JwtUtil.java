package com.emnuelht.API.Delivery.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {
    private final SecretKey secretKey;

    public JwtUtil(@Value("${aes.secret}") String secret) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String id) {
        long expiration = 60 * 15 * 1000; // 15 minutos
        return Jwts.builder()
                .subject(id)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(secretKey, Jwts.SIG.HS256)
                .compact();
    }

    public String generateRefreshToken(String id) {
        long refreshTokenExpirationMs = 60 * 40 * 1000; // 40 minutos *TESTE*
//        long refreshTokenExpirationMs = 7 * 24 * 60 * 60 * 1000; // 7 dias
        return Jwts.builder()
                .subject(id)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + refreshTokenExpirationMs))
                .signWith(secretKey, Jwts.SIG.HS256)
                .compact();
    }

    public String extractId(String token) {
        try {
            return parseToken(token).getSubject();
        } catch (Exception e) {
            return null; // Retorna null em caso de erro
        }
    }

    public boolean isTokenValid(String token, String id) {
        try {
            return parseToken(token).getSubject().equals(id) && !isTokenExpired(token);
        } catch (Exception e) {
            return false; // Retorna falso em caso de erro
        }
    }

    public boolean isTokenExpired(String token) {
        try {
            return parseToken(token).getExpiration().before(new Date());
        } catch (Exception e) {
            return true; // Considera expirado em caso de erro
        }
    }

    public boolean isRefreshTokenValid(String token, String userId) {
        try {
            Claims claims = parseToken(token);
            return claims.getSubject().equals(userId) && !isRefreshTokenExpired(token);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRefreshTokenExpired(String token) {
        try {
            return parseToken(token).getExpiration().before(new Date());
        } catch (Exception e) {
            return true; // Considera expirado em caso de erro
        }
    }

    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
