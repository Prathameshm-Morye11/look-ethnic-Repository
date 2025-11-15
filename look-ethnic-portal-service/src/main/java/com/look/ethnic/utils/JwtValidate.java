package com.look.ethnic.utils;

import org.springframework.beans.factory.annotation.Value;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;


public class JwtValidate {

	private static final String SECRET_KEY = "q3t6w9zCFJNcQfTjWnZr4u7xDGKaPdSgUkXp2s5v8yBEHMbQeTh";

	public static String validateToken(String token) {
		//Claims claims = Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody();
		
		//SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
		
		SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
		
		Claims claims = Jwts.parserBuilder()
	            .setSigningKey(key)
	            .build()
	            .parseClaimsJws(token)
	            .getBody();

		String usercode = claims.getSubject(); // Extract subject
		System.out.println("Username from token: " + usercode);
		return usercode;
	}

}
