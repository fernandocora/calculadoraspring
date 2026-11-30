package org.example.calculadoraspring.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Getter
    @Value("${jwt.expiracao-minutos}")
    private Long expiracaoMinutos;

    public String generateToken(String usuario, String senha, boolean lembrar) {
        long minutos = expiracaoMinutos;

        if (lembrar) {
            minutos = 24 * 60;
        }

        Date agora = new Date();
        Date expiracao = new Date(agora.getTime() + minutos * 60_000L);

        return Jwts.builder()
                .setSubject(usuario)
                .claim("usuario", usuario)
                .claim("senha", senha)
                .setIssuedAt(agora)
                .setExpiration(expiracao)
                .signWith(signingKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(signingKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key signingKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

}
