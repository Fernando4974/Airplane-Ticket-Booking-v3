package com.VillaBooking.early.infrastructure.adapter.output.security;

import com.VillaBooking.early.domain.model.user.User;
import com.VillaBooking.early.domain.portOut.TokenServicePortOut;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


import java.util.Date;

@Component
public class JwtServiceAdapter  implements TokenServicePortOut {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expirationTime;

    @Override
    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getEmail().value())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+ expirationTime))
                .signWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
                .compact();
    }

    @Override
    public boolean validateToken(String token) {
        return false;
    }

    @Override
    public String getUsernameFromToken(String token) {
        return "";
    }
}
