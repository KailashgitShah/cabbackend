package com.cab.config;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtUtil {

    // Method to generate JWT token
    public String generateJwtToken(Authentication authentication) {
        SecretKey key = Keys.hmacShaKeyFor(JwtSecurityContext.JWT_KEY.getBytes());
        
        // Build the JWT token with issuer, issued date, expiration, and custom claim
        String jwt = Jwts.builder()
                .setIssuer("code kailash")
                .setIssuedAt(new Date())
                .setExpiration(new Date(new Date().getTime() + 864000000)) // Expiration time (10 days)
                .claim("email", authentication.getName()) // Add the user's email as a claim
                .signWith(key) // Sign with the secret key
                .compact();
        
        return jwt;
    }

    // Method to extract the email from a JWT token
    public String getEmailFromJwt(String jwt) {
        SecretKey key = Keys.hmacShaKeyFor(JwtSecurityContext.JWT_KEY.getBytes()); // Same secret key for verification
        
        // Parse the claims from the JWT token
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(jwt)
                .getBody();
        
        // Extract the "email" claim from the token
        String email = String.valueOf(claims.get("email"));
        
        return email;
    }
}
