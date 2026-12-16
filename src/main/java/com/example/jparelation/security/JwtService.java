package com.example.jparelation.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;


@Service
public class JwtService
{
    private SecretKey secretKey = Jwts.SIG.HS256.key().build();

    public String generateToken(String userName)
    {
        return Jwts.builder()
                .subject(userName)
                .issuedAt(new Date())
                .expiration( new Date(System.currentTimeMillis() * 1000 * 60 * 15))
                .signWith(secretKey)
                .compact();
    }

    public Claims extraclALlClaims(String token)
    {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getUserName(String token)
    {
        return extraclALlClaims(token).getSubject();
    }

    public boolean isTokenValidForUser(String userName,String token)
    {
        String extractedUserName = getUserName(token);

        return extractedUserName.equals(userName);
    }

}
