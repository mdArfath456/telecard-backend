package com.card.TeleCard.REPOSITORY;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.card.TeleCard.ENTITY.Role;
import com.card.TeleCard.ENTITY.User;
import com.card.TeleCard.ENTITY.UserStatus;

public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);

	Optional<User> findByPhone(String phone);

	boolean existsByEmail(String email);

	boolean existsByPhone(String phone);

	List<User> findAllByRole(Role role);

	List<User> findAllByStatus(UserStatus status);

	long countByRole(Role role);

	long countByStatus(UserStatus status);
}
