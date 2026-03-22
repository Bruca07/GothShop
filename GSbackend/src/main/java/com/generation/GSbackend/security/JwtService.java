package com.generation.GSbackend.security;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.generation.GSbackend.model.Admin;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;
import java.security.Key;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

//genera e valida i token
@Service
public class JwtService {
    // 1- L'admin fa il login → il server crea un token e lo firma con questa chiave segreta
    // 2- L'admin fa una richiesta → manda il token
    // 3- Il server verifica la firma usando la stessa chiave segreta
    // 4- Se la firma combacia → token valido, se no → token falso 

    private static final String SECRET = "404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970";


    private static final long EXPIRATION_TIME = 864_000_000; // 10 days

    // Ora genero il Token:
    public String generateToken(Admin admin) {

    Map<String, Object> claims = new HashMap<>();
    claims.put("username", admin.getUsername());

    return Jwts.builder()
        .setClaims(claims) //metto i dati dentro il token
        .setSubject(admin.getUsername()) // qui dico chi è il proprietario del token
        .setIssuedAt(new Date()) // quando è stato creato
        .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) //la scadenza(10 giorni)
        .signWith(getSigningKey(), SignatureAlgorithm.HS256) // firmo il token con la chiave segreta
        .compact(); // trasformo il token come stringada mandare al client
    }

    private Key getSigningKey() {
    byte[] keyBytes = Decoders.BASE64.decode(SECRET);
    return Keys.hmacShaKeyFor(keyBytes);
}

// Estrae l'username dal token
public String extractUsername(String token) {
    return Jwts.parserBuilder()
            .setSigningKey(getSigningKey())
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
}

// Verifica se il token è valido
public boolean isTokenValid(String token) {
    try {
        Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token);
        return true;
    } catch (Exception e) {
        return false;
    }
    }
}
