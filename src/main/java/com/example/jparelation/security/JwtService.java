package com.example.jparelation.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService
{

    private final SecretKey secretKey = Jwts.SIG.HS256.key().build();

    public String generateTokens(String username)
    {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 *15 ))
                .signWith(secretKey)
                .compact();
    }

    private Claims extractAllClaims(String token)
    {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUserName(String token)
    {
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(String token,String username)
    {
        String extractedUserName = extractUserName(token);

       return extractedUserName.equals(username);

    }

}
