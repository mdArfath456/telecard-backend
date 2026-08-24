package com.card.TeleCard.CONTROLLER;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.card.TeleCard.DTO.USER.UserResponse;
import com.card.TeleCard.ENTITY.Role;
import com.card.TeleCard.SERVICE.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

	private final AdminService adminService;

	public AdminController(AdminService adminService) {
		this.adminService = adminService;
	}

	@GetMapping("/users")
	public ResponseEntity<List<UserResponse>> getAllUsers() {

		return ResponseEntity.ok(adminService.getAllUsers());
	}

	@GetMapping("/users/customers")
	public ResponseEntity<List<UserResponse>> getCustomers() {

		return ResponseEntity.ok(adminService.getCustomers());
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<UserResponse> getUser(@PathVariable Long id) {

		return ResponseEntity.ok(adminService.getUserById(id));
	}

	@PutMapping("/users/{id}/block")
	public ResponseEntity<UserResponse> blockUser(@PathVariable Long id) {

		return ResponseEntity.ok(adminService.blockUser(id));
	}

	@PutMapping("/users/{id}/activate")
	public ResponseEntity<UserResponse> activateUser(@PathVariable Long id) {

		return ResponseEntity.ok(adminService.activateUser(id));
	}

	@DeleteMapping("/users/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable Long id) {

		adminService.deleteUser(id);

		return ResponseEntity.ok(new MessageResponse(true, "User deleted successfully"));
	}

	@PutMapping("/users/{id}/role")
	public ResponseEntity<UserResponse> changeRole(@PathVariable Long id, @RequestParam Role role) {

		return ResponseEntity.ok(adminService.changeUserRole(id, role));
	}

	private record MessageResponse(boolean success, String message) {
	}
}
