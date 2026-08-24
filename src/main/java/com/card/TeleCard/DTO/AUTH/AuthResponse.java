package com.card.TeleCard.DTO.AUTH;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class AuthResponse {

	private String accessToken;

	private String tokenType;

	private Long userId;

	private String name;

	private String email;

	private String role;

	@JsonIgnore
	private String refreshToken;

	public AuthResponse() {
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public String getTokenType() {
		return tokenType;
	}

	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@JsonIgnore
	public String getRefreshToken() {
		return refreshToken;
	}

	@JsonIgnore
	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}