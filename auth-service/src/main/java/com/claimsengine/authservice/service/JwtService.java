package com.claimsengine.authservice.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    // A 256-bit secure secret key (Base64 encoded) used to sign our tokens.
    // In a real company, this is hidden in AWS Secrets Manager, never in the code!
    private static final String SECRET_KEY = "404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970";

    public String generateToken(String username, String role) {
        return Jwts.builder()
                .subject(username) // Updated syntax
                .claim("role", role)
                .issuedAt(new Date(System.currentTimeMillis())) // Updated syntax
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // Updated syntax
                .signWith(getSignInKey()) // Algorithm is now automatically inferred from the SecretKey
                .compact();
    }

    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        // Keys.hmacShaKeyFor now returns a SecretKey instead of a generic Key
        return Keys.hmacShaKeyFor(keyBytes);
    }
}