package com.card.TeleCard.CONTROLLER;

import com.card.TeleCard.DTO.AUTH.AuthResponse;
import com.card.TeleCard.DTO.AUTH.LoginRequest;
import com.card.TeleCard.DTO.AUTH.RegisterRequest;
import com.card.TeleCard.SERVICE.AuthService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Value("${jwt.cookie.name:jwt}")
    private String accessCookieName;

    @Value("${jwt.refresh-cookie.name:refreshJwt}")
    private String refreshCookieName;

    @Value("${jwt.cookie.secure:false}")
    private boolean secureCookie;

    @Value("${jwt.cookie.same-site:Lax}")
    private String sameSite;

    @Value("${jwt.expiration:900000}")
    private long accessTokenExpirationMs;

    @Value("${jwt.refresh-expiration:604800000}")
    private long refreshTokenExpirationMs;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {

        AuthResponse response = authService.register(request);

        return withAuthenticationCookies(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);

        return withAuthenticationCookies(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(HttpServletRequest request) {

        String refreshToken = getCookieValue(request, refreshCookieName);

        try {
            AuthResponse response = authService.refresh(refreshToken);
            return withAuthenticationCookies(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {

        ResponseCookie accessCookie = createCookie(accessCookieName, "", 0);
        ResponseCookie refreshCookie = createCookie(refreshCookieName, "", 0);

        return ResponseEntity.noContent()
                .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .build();
    }

    private ResponseEntity<AuthResponse> withAuthenticationCookies(AuthResponse response) {

        ResponseCookie accessCookie = createCookie(accessCookieName, response.getAccessToken(), accessTokenExpirationMs / 1000);
        ResponseCookie refreshCookie = createCookie(refreshCookieName, response.getRefreshToken(), refreshTokenExpirationMs / 1000);

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(response);
    }

    private ResponseCookie createCookie(String name, String value, long maxAgeSeconds) {

        return ResponseCookie.from(name, value)
                .httpOnly(true)
                .secure(secureCookie)
                .path("/")
                .maxAge(maxAgeSeconds)
                .sameSite(sameSite)
                .build();
    }

    private String getCookieValue(HttpServletRequest request, String name) {

        if (request.getCookies() == null) {
            return null;
        }

        for (Cookie cookie : request.getCookies()) {
            if (name.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }

        return null;
    }
}
