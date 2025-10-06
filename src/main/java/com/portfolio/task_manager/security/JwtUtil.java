package com.portfolio.task_manager.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.Collections;
import java.util.Date;
import java.util.Optional;

@Component
public class JwtUtil {

    private String jwtSecret;

    public JwtUtil(@Value("${jwt.secret}") String jwtSecret) {
        this.jwtSecret = jwtSecret;
    }

    public String generateJwt(String username, String role) {
        Key key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        String data = username + ';' + role;
        return Jwts.builder()
                .subject(data)
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime() + Duration.ofHours(10).toMillis()))
                .signWith(key)
                .compact();
    }

    public Optional<String> parseJwt(String token) throws JwtException{
        Jwt<?, ?> jwt;
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        Jws<Claims> jws = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);

        return Optional.of(jws.getBody().getSubject());
    }

    public String[] getJwtInfo(String jwt) {
        String token = jwt.substring(7);
        Optional<String> parsedToken = parseJwt(token);
        return parsedToken.map(s -> s.split(";")).orElse(null);
    }
}
