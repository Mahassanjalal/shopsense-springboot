package com.shopsense.security;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.shopsense.exception.TokenExpiredException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final String SECRET_KEY = "Rzvq27ENrTsFB+Vd6VFwpJXa6rU27MGmy9QUOAtxp8rRFP4cZFf4DW/qqHN7ij1d";
	
	// generate token with user
	public String generateToken(UserDetails userDetails) {
		return generateToken(new HashMap<>(), userDetails);
	}
	
	// generate token with user and extra claims
	public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
		return Jwts
				.builder()
				.setClaims(extraClaims)
				.setSubject(userDetails.getUsername())
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
				.signWith(getSignInKey(), SignatureAlgorithm.HS256)
				.compact();
	}

	// get user name from token
	public String extractUsername(String token) {
		return extractClaim(token, Claims::getSubject);
	}

	// token validation check
	public boolean isTokenValid(String token, UserDetails userDetails) {
		final String username = extractUsername(token);
		return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
	}

	
	// helper methods
	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	private Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}

	public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}

	public Claims extractAllClaims(String token) {
		try {
			return Jwts.parserBuilder().setSigningKey(getSignInKey()).build().parseClaimsJws(token).getBody();
		}
		catch (ExpiredJwtException e) {
			throw new TokenExpiredException("Token is expired", e); // Replace with your custom exception
		} catch (SignatureException e) {
			throw new RuntimeException("Invalid token signature", e); // Replace with your custom exception
		} catch (Exception e) {
			throw new RuntimeException("Invalid token", e); // Replace with your custom exception
		}

	}
	
	private Key getSignInKey() {
		byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(keyBytes);
	}

//	public String validateTokenAndGetUsername(final String token) {
//		try {
//			return verifier.verify(token).getSubject();
//		} catch (final JWTVerificationException verificationEx) {
//			log.warn("token invalid: {}", verificationEx.getMessage());
//			return null;
//		}
//	}
}
