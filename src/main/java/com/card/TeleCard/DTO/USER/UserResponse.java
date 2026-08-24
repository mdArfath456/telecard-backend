package com.card.TeleCard.DTO.USER;

import java.time.LocalDateTime;

import com.card.TeleCard.ENTITY.Role;
import com.card.TeleCard.ENTITY.UserStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {

	private Long id;

	private String name;

	private String email;

	private String phone;

	private Role role;

	private UserStatus status;

	private boolean enabled;

	private LocalDateTime createdAt;

	public UserResponse(Long id, String name, String email, String phone, Role role, UserStatus status, boolean enabled,
			LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.role = role;
		this.status = status;
		this.enabled = enabled;
		this.createdAt = createdAt;
	}

	// No-argument constructor
	public UserResponse() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public UserStatus getStatus() {
		return status;
	}

	public void setStatus(UserStatus status) {
		this.status = status;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}