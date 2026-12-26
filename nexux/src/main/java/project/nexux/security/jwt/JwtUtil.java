package project.nexux.security.jwt;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;


public class JwtUtil {
	private final String SECRETKEY = "a66c617baefdaa66b62441459ce783da6b17ae4add6bd2f38a50b347bf92cfc5ede49c8ef83d6fd93ff39e4e8e48adaef9de960d929d1573c1dc14c135c91b72";
	private final long EXPIRATION = 1000*2000;
	
	private Key getSignKey() {
	
		return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRETKEY));
	}
	
	public String generateToken(String userName) {
		Date expiry = new Date(System.currentTimeMillis()+EXPIRATION);
		Key key = getSignKey();
		
		return Jwts.builder()
				.subject(userName)
				.issuedAt(new Date())
				.expiration(expiry)
				.signWith(key)
				.compact();
	}
	
	public boolean validateToken(String userName,String token) {
		final String tokenUserName = extractuserName(token);
		return ((tokenUserName.equals(userName))&&(isTokenValid(token)));
	}
	
	public String extractuserName(String token) {
		return extractClaim(token,Claims::getSubject);
	}
	
	private Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}
	
	private boolean isTokenValid(String token) {
		final Date expiration = extractExpiration(token);
		return expiration.after(new Date());
		
	}
	
	private <T> T extractClaim(String token,Function<Claims, T> claimsResolver) {
		final Claims claims= Jwts.parser()
		.verifyWith((SecretKey)getSignKey())
		.build()
		.parseSignedClaims(token)
		.getPayload();
		
		return claimsResolver.apply(claims);
	}
	
}
