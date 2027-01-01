package project.nexux.security.jwt;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {

	private final String SECRETKEY = "584450c2e60e271b402aac6cf4bceb25b85b9731a17a054f0f425a4b225ebb18";

	private final String SECRETKEYREFRESHTOKEN = "b96922b229b03675a1324e043c4b86e54703cc58432f12a2ffc3b0c88ff1c01ffc0d68c8ce6fa4e62bcc82d8a42cf62f1af6c0bae0828fcd83147a8d4b09e1c4";

	// Short expiration for testing
	private final long EXPIRATION = 300 * 1000L;
	private final long EXPIRATION_REFRESH_KEY = 5 * 600 * 1000L;

	private SecretKey getSignKey() {
		return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRETKEY));
	}

	private SecretKey getSignKeyRefreshToken() {
		return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRETKEYREFRESHTOKEN));
	}

	// Generate access token
	public String generateToken(String userName) {
		return generateJwt(userName, getSignKey(), EXPIRATION, "ACCESS");
	}

	// Generate refresh token
	public String generateRefreshToken(String userName) {
		return generateJwt(userName, getSignKeyRefreshToken(), EXPIRATION_REFRESH_KEY, "REFRESH");
	}

	// Common token generation method
	private String generateJwt(String userName, SecretKey key, long expiration, String tokenType) {

		return Jwts.builder().subject(userName).claim("tokenType", tokenType).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + expiration)).signWith(key).compact();
	}

	// Validate access token
	public boolean validateToken(String userName, String token) {
		return validateJwt(userName, token, getSignKey(), "ACCESS");
	}

	// Validate refresh token
	public boolean validateRefreshToken(String userName, String token) {
		return validateJwt(userName, token, getSignKeyRefreshToken(), "REFRESH");
	}

	// Common validation method
	private boolean validateJwt(String userName, String token, SecretKey key, String tokenType) {

		try {
			Claims claims = extractClaim(token, Function.identity(), key);

			return userName.equals(claims.getSubject()) && tokenType.equals(claims.get("tokenType", String.class))
					&& claims.getExpiration() != null;

		} catch (JwtException | IllegalArgumentException e) {
			return false;
		}
	}

	// Extract username from access token
	public String extractuserName(String token) {
		return extractClaim(token, Claims::getSubject, getSignKey());
	}

	// Extract username from refresh token
	public String extractRefreshUsername(String token) {
		return extractClaim(token, Claims::getSubject, getSignKeyRefreshToken());
	}

	// Common claim extraction method
	private <T> T extractClaim(String token, Function<Claims, T> claimsResolver, SecretKey key) {

		final Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();

		return claimsResolver.apply(claims);
	}
}