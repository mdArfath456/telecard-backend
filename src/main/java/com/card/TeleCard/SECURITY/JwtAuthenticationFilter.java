package com.card.TeleCard.SECURITY;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Value("${jwt.cookie.name:jwt}")
	private String accessCookieName;

	private final JwtService jwtService;
	private final UserDetailsService userDetailsService;

	public JwtAuthenticationFilter(JwtService jwtService, UserDetailsService userDetailsService) {

		this.jwtService = jwtService;
		this.userDetailsService = userDetailsService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String token = null;

		// 1. First check Authorization header
		String authHeader = request.getHeader("Authorization");

		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			token = authHeader.substring(7);
		}

		// 2. If Authorization header is not present,
		// check JWT cookie
		if (token == null && request.getCookies() != null) {

			for (Cookie cookie : request.getCookies()) {

				if (accessCookieName.equals(cookie.getName())) {
					token = cookie.getValue();
					break;
				}
			}
		}

		// 3. No token found
		if (token == null || token.isBlank()) {
			filterChain.doFilter(request, response);
			return;
		}

		String username;

		// 4. Extract username from JWT
		try {

			username = jwtService.extractUsername(token);

		} catch (Exception e) {

			filterChain.doFilter(request, response);
			return;
		}

		// 5. Authenticate user
		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

			try {

				UserDetails userDetails = userDetailsService.loadUserByUsername(username);

				// 6. Validate JWT
				if (jwtService.isTokenValid(token, userDetails)) {

					UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
							userDetails, null, userDetails.getAuthorities());

					authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

					SecurityContextHolder.getContext().setAuthentication(authentication);
				}

			} catch (Exception e) {

				// Invalid user/token
				SecurityContextHolder.clearContext();
			}
		}

		filterChain.doFilter(request, response);
	}
}