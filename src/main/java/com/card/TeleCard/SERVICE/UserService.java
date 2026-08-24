package com.card.TeleCard.SERVICE;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.card.TeleCard.DTO.USER.ChangePasswordRequest;
import com.card.TeleCard.DTO.USER.UpdateProfileRequest;
import com.card.TeleCard.DTO.USER.UserResponse;
import com.card.TeleCard.ENTITY.User;
import com.card.TeleCard.ENTITY.UserStatus;
import com.card.TeleCard.REPOSITORY.UserRepository;

@Service
@Transactional
public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Transactional(readOnly = true)
	public UserResponse getCurrentUser(String email) {

		User user = findByEmail(email);

		return convertToResponse(user);
	}

	public UserResponse updateProfile(String email, UpdateProfileRequest request) {

		User user = findByEmail(email);

		String newPhone = request.getPhone().trim();

		if (!user.getPhone().equals(newPhone) && userRepository.existsByPhone(newPhone)) {

			throw new IllegalArgumentException("Phone number already registered");
		}

		user.setName(request.getName().trim());
		user.setPhone(newPhone);

		userRepository.save(user);

		return convertToResponse(user);
	}

	public void changePassword(String email, ChangePasswordRequest request) {

		if (!request.getNewPassword().equals(request.getConfirmPassword())) {

			throw new IllegalArgumentException("New passwords do not match");
		}

		User user = findByEmail(email);

		if (!user.getPassword().equals(request.getCurrentPassword())) {

			throw new IllegalArgumentException("Current password is incorrect");
		}

		if (user.getPassword().equals(request.getNewPassword())) {

			throw new IllegalArgumentException("New password must be different");
		}

		user.setPassword(request.getNewPassword());

		userRepository.save(user);
	}

	public void deactivateAccount(String email) {

		User user = findByEmail(email);

		user.setStatus(UserStatus.DELETED);
		user.setEnabled(false);

		userRepository.save(user);
	}

	private User findByEmail(String email) {

		return userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
	}

	private UserResponse convertToResponse(User user) {

		UserResponse response = new UserResponse();

		response.setId(user.getId());
		response.setName(user.getName());
		response.setEmail(user.getEmail());
		response.setPhone(user.getPhone());
		response.setRole(user.getRole());
		response.setStatus(user.getStatus());
		response.setEnabled(user.isEnabled());
		response.setCreatedAt(user.getCreatedAt());

		return response;
	}
}