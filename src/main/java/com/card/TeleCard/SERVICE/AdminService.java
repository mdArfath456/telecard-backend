package com.card.TeleCard.SERVICE;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.card.TeleCard.DTO.USER.UserResponse;
import com.card.TeleCard.ENTITY.Role;
import com.card.TeleCard.ENTITY.User;
import com.card.TeleCard.ENTITY.UserStatus;
import com.card.TeleCard.REPOSITORY.UserRepository;

@Service
@Transactional
public class AdminService {

	private final UserRepository userRepository;

	public AdminService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Transactional(readOnly = true)
	public List<UserResponse> getAllUsers() {

		return userRepository.findAll().stream().map(this::convertToResponse).toList();
	}

	@Transactional(readOnly = true)
	public List<UserResponse> getCustomers() {

		return userRepository.findAllByRole(Role.USER).stream().map(this::convertToResponse).toList();
	}

	@Transactional(readOnly = true)
	public UserResponse getUserById(Long id) {

		User user = findUser(id);

		return convertToResponse(user);
	}

	public UserResponse blockUser(Long id) {

		User user = findUser(id);

		if (user.getRole() == Role.ADMIN) {

			throw new IllegalArgumentException("Admin account cannot be blocked");
		}

		user.setStatus(UserStatus.BLOCKED);
		user.setEnabled(false);

		userRepository.save(user);

		return convertToResponse(user);
	}

	public UserResponse activateUser(Long id) {

		User user = findUser(id);

		user.setStatus(UserStatus.ACTIVE);
		user.setEnabled(true);

		userRepository.save(user);

		return convertToResponse(user);
	}

	public void deleteUser(Long id) {

		User user = findUser(id);

		if (user.getRole() == Role.ADMIN) {

			throw new IllegalArgumentException("Admin account cannot be deleted");
		}

		user.setStatus(UserStatus.DELETED);
		user.setEnabled(false);

		userRepository.save(user);
	}

	public UserResponse changeUserRole(Long id, Role role) {

		User user = findUser(id);

		user.setRole(role);

		userRepository.save(user);

		return convertToResponse(user);
	}

	private User findUser(Long id) {

		return userRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("User not found with id: " + id));
	}

	private UserResponse convertToResponse(User user) {

		return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getPhone(), user.getRole(),
				user.getStatus(), user.isEnabled(), user.getCreatedAt());
	}
}
