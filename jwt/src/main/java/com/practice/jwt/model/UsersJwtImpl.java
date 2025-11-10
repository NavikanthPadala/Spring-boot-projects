package com.practice.jwt.model;

import java.util.Date;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.WeakKeyException;

public class UsersJwtImpl {

	String secretKey="navikanth12345hnajiloeikhjfjjbdhjllfoupiokdjdkdkddddddddddddddddddddddd";
	
	//token generation
	public String getUserToken(UserLogin user) {
	
		return Jwts
		.builder()
		.subject(user.getUsername())
		.issuer("navikanth_org")
		.issuedAt(new Date(System.currentTimeMillis()))
		.expiration(new Date(System.currentTimeMillis()+60000))
		.signWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
		.compact();
	}

	
	
	//token validation
	
		public boolean isTokenValid(String token) {
			
			try {
				Jwts
				.parser()
				.verifyWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
				.build()
				.parseSignedClaims(token);
				return true;
			} catch (Exception e) {
				return false;
			}

		}
}	
