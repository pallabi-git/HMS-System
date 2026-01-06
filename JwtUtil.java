package com.hms.user.jwt;

import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
public class JwtUtil {

    private static final String SECRET_KEY = "u4W8vbdO3qT1LJ1r7fZx1m2Q9yS5vBtC8jE6pY0hR3uF9kP2dA7cV4sN1wG8tZQH3mY6rB0kJ5sP2eX7fV9dQ4lM1jU8oR3s==";
    private static final Long JWT_TOKEN_VALIDITY = 2*60*60L;

    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        CustomUserDetails user = (CustomUserDetails) userDetails;
        claims.put("id", user.getId());
        claims.put("email", user.getEmail());
        claims.put("role", user.getRole());
        claims.put("name", user.getName());
        return doGenerateToken(claims,user.getEmail());
    }

    public String doGenerateToken(Map<String, Object> claims, String subject) {
        return Jwts.builder().setSubject(subject).setClaims(claims).
                setIssuedAt(new Date(System.currentTimeMillis())).
                setExpiration(new Date(System.currentTimeMillis()+JWT_TOKEN_VALIDITY*1000)).
                signWith(SignatureAlgorithm.HS512, SECRET_KEY).compact();
    }
}
