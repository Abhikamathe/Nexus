package project.nexux.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;

import project.nexux.DTO.LoginRequestDTO;
import project.nexux.service.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequestDTO request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        String username = authentication.getName();

        String accessToken =
                jwtService.generateAccessToken(username);

        String refreshToken =
                jwtService.generateRefreshToken(username);

        ResponseCookie accessCookie = ResponseCookie
                .from("accessToken", accessToken)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(900)
                .sameSite("Lax")
                .build();

        ResponseCookie refreshCookie = ResponseCookie
                .from("refreshToken", refreshToken)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(1296000)
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body("Login successful");
    }

@PostMapping("/refresh")
public ResponseEntity<String> refresh(
        jakarta.servlet.http.HttpServletRequest request) {

    String refreshToken = null;

    jakarta.servlet.http.Cookie[] cookies = request.getCookies();

    if (cookies != null) {
        for (jakarta.servlet.http.Cookie cookie : cookies) {
            if ("refreshToken".equals(cookie.getName())) {
                refreshToken = cookie.getValue();
                break;
            }
        }
    }

    if (refreshToken == null) {
        return ResponseEntity.status(401)
                .body("Refresh token not found");
    }

    try {
        String username = jwtService.extractUsername(refreshToken);

        if (!jwtService.isRefreshTokenValid(refreshToken, username)) {
            return ResponseEntity.status(401)
                    .body("Invalid refresh token");
        }

        String newAccessToken =
                jwtService.generateAccessToken(username);

        org.springframework.http.ResponseCookie accessCookie =
                org.springframework.http.ResponseCookie
                    .from("accessToken", newAccessToken)
                    .httpOnly(true)
                    .secure(false)
                    .path("/")
                    .maxAge(900)
                    .sameSite("Lax")
                    .build();

        return ResponseEntity.ok()
                .header(
                    org.springframework.http.HttpHeaders.SET_COOKIE,
                    accessCookie.toString()
                )
                .body("Access token refreshed successfully");

    } catch (Exception e) {
        return ResponseEntity.status(401)
                .body("Invalid or expired refresh token");
    }
}

@PostMapping("/logout")
public ResponseEntity<String> logout() {

    ResponseCookie accessCookie = ResponseCookie.from("accessToken", "")
            .httpOnly(true)
            .secure(false)
            .path("/")
            .maxAge(0)
            .sameSite("Lax")
            .build();

    ResponseCookie refreshCookie = ResponseCookie.from("refreshToken", "")
            .httpOnly(true)
            .secure(false)
            .path("/")
            .maxAge(0)
            .sameSite("Lax")
            .build();

    return ResponseEntity.ok()
            .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
            .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
            .body("Logout successful");
}

}