package project.nexux.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.access-expiration}")
    private long accessExpiration;

    @Value("${app.jwt.refresh-expiration}")
    private long refreshExpiration;

    // Secret key
    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Generate Access Token
    public String generateAccessToken(String username) {
        return generateToken(username, accessExpiration, "access");
    }

    // Generate Refresh Token
    public String generateRefreshToken(String username) {
        return generateToken(username, refreshExpiration, "refresh");
    }

    // Common token generation method
    private String generateToken(String username, long expiration, String tokenType) {

        Date now = new Date();
        Date expiry = new Date(now.getTime() + expiration);

        return Jwts.builder()
                .subject(username)
                .claim("type", tokenType)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(getSigningKey())
                .compact();
    }

    // Extract username from token
    public String extractUsername(String token) {

        return getClaims(token).getSubject();
    }

    // Read token claims
    private Claims getClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Validate Access Token only
    public boolean isTokenValid(String token, String username) {

        try {
            Claims claims = getClaims(token);

            return claims.getSubject().equals(username)
                    && "access".equals(claims.get("type", String.class));

        } catch (Exception e) {
            return false;
        }
    }

    // Validate Refresh Token only
    public boolean isRefreshTokenValid(String token, String username) {

        try {
            Claims claims = getClaims(token);

            return claims.getSubject().equals(username)
                    && "refresh".equals(claims.get("type", String.class));

        } catch (Exception e) {
            return false;
        }
    }
}