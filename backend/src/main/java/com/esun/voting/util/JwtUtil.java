package com.esun.voting.util;

import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Component
public class JwtUtil {
	
	@Value("${jwt.secret.key}")
	private String secretString;
	
	private SecretKey secretKey;
	private final long expireTime = 1000 * 60 * 60 * 24; // 1 天
	
	@PostConstruct
	public void init() {
		this.secretKey = Keys.hmacShaKeyFor(secretString.getBytes());
	}
	
	public String generateToken(String username, String role) {
		return Jwts.builder()
				.subject(username)
				.claim("role", role)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + expireTime))
				.signWith(secretKey)
				.compact();
	}
	
	public Claims getClaims(String token) {
		return Jwts.parser()
				.verifyWith(secretKey)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
}