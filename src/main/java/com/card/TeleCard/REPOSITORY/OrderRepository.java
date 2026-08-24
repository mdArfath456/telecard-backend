package com.card.TeleCard.REPOSITORY;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.card.TeleCard.ENTITY.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

	List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);

	Optional<Order> findByIdAndUserId(Long orderId, Long userId);

	Optional<Order> findByOrderNumber(String orderNumber);

	List<Order> findAllByOrderByCreatedAtDesc();
}