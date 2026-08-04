package org.radon.reactivebookshop.common;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.val;
import org.radon.reactivebookshop.user.domain.Role;
import org.radon.reactivebookshop.user.domain.TokenType;
import org.radon.reactivebookshop.user.domain.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Date;
import java.util.Objects;

@Component
public class JWTUtil {

    @Value("${app.security.jwt.SECRET:}")
    private String jwtSecret;
    @Value("${app.security.jwt.ACCESS_TOKEN_VALIDITY_SECONDS:3600}")
    private Long accessTokenValiditySeconds;
    @Value("${app.security.jwt.REFRESH_TOKEN_VALIDITY_SECONDS:36000}")
    private Long refreshTokenValiditySeconds;

    private String tokenGenerator(UserDetails user, Long expiration, TokenType tokenType) {
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("authorities", user.getAuthorities())
                .claim("tokenType", tokenType)
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plusSeconds(expiration)))
                .signWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                .compact();
    }


    public String generateAccessToken(UserDetails userDetails) {
        return tokenGenerator(userDetails, accessTokenValiditySeconds, TokenType.ACCESS);
    }

    public String generateRefreshToken(UserDetails userDetails) {
        return tokenGenerator(userDetails, refreshTokenValiditySeconds, TokenType.REFRESH);
    }

    public String extractUserName(String token) {
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public Boolean isTokenExpired(String token) {
        val date = Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();
        return date.before(Date.from(Instant.now()));
    }

    public TokenType extractTokenType(String token) {
        val body = Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return TokenType.valueOf(body.get("tokenType").toString());
    }

    public Boolean isTokenValid(String token,UserDetails userDetails) {
        val userName = extractUserName(token);
        return Objects.equals(userName, userDetails.getUsername()) && isTokenExpired(token);
    }

    public User extractUser(String token) {
        val body = Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(jwtSecret.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload();

        val authoritiesClaim = body.get("authorities").toString();

        val authoritiesString = authoritiesClaim.split(",");


        return new User.Builder()
                .setEmail(body.getSubject())
                .setRole(Role.valueOf(authoritiesString[0]))
                .build();
    }


}
