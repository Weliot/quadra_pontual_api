package br.com.quadrapontual.quadra_pontual_backend.service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class AcessoService {

    @Value("${spring.datasource.password.encoder.secret}")
    private String secretKey;
    
    public String gerarAuthToken (String nomeUsuario, String Key) {

        if (nomeUsuario == null) {
            return "Nome do usuário é obrigatório!";
        }

        if (Key == null) {
            return "Chave do usuário é obrigatória!";
        }

        if (!"123456abc".equals(Key)) {
            return "Chave de usuário incorreta!";
        }

        SecretKey keyBytes = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
            .subject(nomeUsuario)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + 360000))
            .signWith(keyBytes)
            .compact();
    }

    public String validarToken(String token) {
        try {
            SecretKey keyBytes = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
            return Jwts.parser()
                    .verifyWith(keyBytes)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        } catch (ExpiredJwtException e) {
        
        return null;

        }
    }
}
