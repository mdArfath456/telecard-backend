package com.card.TeleCard.CONTROLLER;

import org.springframework.http.ResponseEntity;

import com.card.TeleCard.DTO.USER.ChangePasswordRequest;
import com.card.TeleCard.DTO.USER.UpdateProfileRequest;
import com.card.TeleCard.DTO.USER.UserResponse;
import com.card.TeleCard.SERVICE.UserService;

import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/profile")
	public ResponseEntity<UserResponse> getProfile(Authentication authentication) {

		String email = authentication.getName();

		return ResponseEntity.ok(userService.getCurrentUser(email));
	}

	@PutMapping("/profile")
	public ResponseEntity<UserResponse> updateProfile(Authentication authentication,
			@Valid @RequestBody UpdateProfileRequest request) {

		String email = authentication.getName();

		return ResponseEntity.ok(userService.updateProfile(email, request));
	}

	@PutMapping("/change-password")
	public ResponseEntity<?> changePassword(Authentication authentication,
			@Valid @RequestBody ChangePasswordRequest request) {

		String email = authentication.getName();

		userService.changePassword(email, request);

		return ResponseEntity.ok(new MessageResponse(true, "Password changed successfully"));
	}

	@DeleteMapping("/account")
	public ResponseEntity<?> deactivateAccount(Authentication authentication) {

		String email = authentication.getName();

		userService.deactivateAccount(email);

		return ResponseEntity.ok(new MessageResponse(true, "Account deactivated successfully"));
	}

	private record MessageResponse(boolean success, String message) {
	}
}
