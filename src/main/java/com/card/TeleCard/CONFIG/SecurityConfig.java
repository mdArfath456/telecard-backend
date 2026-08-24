package com.card.TeleCard.CONFIG;

import com.card.TeleCard.SECURITY.JwtAuthenticationFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http
				// Disable CSRF because authentication is JWT based
				.csrf(csrf -> csrf.disable())

				// Enable CORS configuration
				.cors(cors -> {
				})

				// Do not create HTTP sessions
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.authorizeHttpRequests(auth -> auth

						// Authentication endpoints
						.requestMatchers("/api/auth/**").permitAll()

						// Admin card endpoints
						.requestMatchers("/api/cards/admin/**").hasRole("ADMIN")

						// Public GET card endpoints
						.requestMatchers(HttpMethod.GET, "/api/cards/**").permitAll()

						// Other card operations require ADMIN
						.requestMatchers("/api/cards/**").hasRole("ADMIN")

						// Admin category endpoints
						.requestMatchers("/api/categories/admin/**").hasRole("ADMIN")

						// Public GET category endpoints
						.requestMatchers(HttpMethod.GET, "/api/categories/**").permitAll()

						// Other category operations require ADMIN
						.requestMatchers("/api/categories/**").hasRole("ADMIN")

						// Cart
						.requestMatchers("/api/cart/**").hasRole("USER")

						// Admin
						.requestMatchers("/api/admin/**").hasRole("ADMIN")

						// User
						.requestMatchers(HttpMethod.GET, "/api/user/profile").authenticated()
						.requestMatchers("/api/user/**").hasRole("USER")

						// Customer orders
						.requestMatchers("/api/orders/my/**").hasRole("USER")

						.requestMatchers("/api/orders").hasRole("USER")

						// Admin orders
						.requestMatchers("/api/orders/admin/**").hasRole("ADMIN")

						// Customer payments
						.requestMatchers("/api/payments/order/**").hasRole("USER")

						// Admin payments
						.requestMatchers("/api/payments/admin/**").hasRole("ADMIN")

						// Everything else requires authentication
						.anyRequest().authenticated())

				// JWT filter must execute before Spring's username/password filter
				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}