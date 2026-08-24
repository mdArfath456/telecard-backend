package com.card.TeleCard.REPOSITORY;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.card.TeleCard.ENTITY.Payment;
import com.card.TeleCard.ENTITY.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

	Optional<Payment> findByOrderId(Long orderId);

	Optional<Payment> findByIdAndOrderUserId(Long paymentId, Long userId);

	List<Payment> findAllByOrderByCreatedAtDesc();

	List<Payment> findByStatusOrderByCreatedAtDesc(PaymentStatus status);

	boolean existsByOrderId(Long orderId);

	boolean existsByUtrNumber(String utrNumber);
}