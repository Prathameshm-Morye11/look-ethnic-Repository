package com.look.ethnic.utils;

import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class JwtGenerator {

	public static String generateToken(String usercode) {

		final String secret_key = "q3t6w9z$C&F)J@NcQfTjWnZr4u7x!A%D*G-KaPdSgUkXp2s5v8y/B?E(H+MbQeTh";

		long expirationTime = 1000 * 60 * 60; // 1 hour
		Date now = new Date();
		Date expirationDate = new Date(now.getTime() + expirationTime);

		return Jwts.builder().setSubject(usercode).setIssuedAt(now).setExpiration(expirationDate)
				.signWith(SignatureAlgorithm.HS256, secret_key).compact();

	}
}
