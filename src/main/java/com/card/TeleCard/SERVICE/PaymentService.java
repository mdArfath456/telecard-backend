package com.card.TeleCard.SERVICE;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.card.TeleCard.DTO.PAYMENT.PaymentResponse;
import com.card.TeleCard.DTO.PAYMENT.PaymentSubmissionRequest;
import com.card.TeleCard.DTO.PAYMENT.PaymentVerificationRequest;
import com.card.TeleCard.ENTITY.Card;
import com.card.TeleCard.ENTITY.CardStatus;
import com.card.TeleCard.ENTITY.Order;
import com.card.TeleCard.ENTITY.OrderItem;
import com.card.TeleCard.ENTITY.OrderStatus;
import com.card.TeleCard.ENTITY.Payment;
import com.card.TeleCard.ENTITY.PaymentStatus;
import com.card.TeleCard.ENTITY.User;
import com.card.TeleCard.REPOSITORY.OrderRepository;
import com.card.TeleCard.REPOSITORY.PaymentRepository;
import com.card.TeleCard.REPOSITORY.UserRepository;

@Service
@Transactional
public class PaymentService {

	private final PaymentRepository paymentRepository;

	private final OrderRepository orderRepository;

	private final UserRepository userRepository;

	private final CloudinaryService cloudinaryService;

	public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository,
			UserRepository userRepository, CloudinaryService cloudinaryService) {

		this.paymentRepository = paymentRepository;

		this.orderRepository = orderRepository;

		this.userRepository = userRepository;

		this.cloudinaryService = cloudinaryService;
	}

	// =====================================================
	// CREATE PAYMENT RECORD
	// =====================================================

	public PaymentResponse createPayment(String email, Long orderId) {

		User user = findUser(email);

		Order order = orderRepository.findByIdAndUserId(orderId, user.getId())
				.orElseThrow(() -> new IllegalArgumentException("Order not found"));

		if (order.getStatus() != OrderStatus.PAYMENT_PENDING) {

			throw new IllegalArgumentException("Payment cannot be created for this order");
		}

		if (paymentRepository.existsByOrderId(orderId)) {

			Payment existingPayment = paymentRepository.findByOrderId(orderId).orElseThrow();

			return convertToResponse(existingPayment);
		}

		Payment payment = new Payment();

		payment.setOrder(order);

		payment.setAmount(order.getTotalAmount());

		payment.setPaymentMethod("MANUAL_QR");

		payment.setStatus(PaymentStatus.PENDING);

		Payment savedPayment = paymentRepository.save(payment);

		return convertToResponse(savedPayment);
	}

	// =====================================================
	// SUBMIT PAYMENT
	// =====================================================

	public PaymentResponse submitPayment(String email, Long orderId, PaymentSubmissionRequest request,
			String screenshotUrl) {

		User user = findUser(email);

		Order order = orderRepository.findByIdAndUserId(orderId, user.getId())
				.orElseThrow(() -> new IllegalArgumentException("Order not found"));

		Payment payment = paymentRepository.findByOrderId(orderId)
				.orElseThrow(() -> new IllegalArgumentException("Payment record not found"));

		if (payment.getStatus() == PaymentStatus.VERIFIED) {

			throw new IllegalArgumentException("Payment has already been verified");
		}

		if (payment.getStatus() == PaymentStatus.SUBMITTED) {

			throw new IllegalArgumentException("Payment is already submitted for verification");
		}

		String utr = request.getUtrNumber().trim();

		if (paymentRepository.existsByUtrNumber(utr)) {

			throw new IllegalArgumentException("This UTR number has already been submitted");
		}

		if (screenshotUrl == null || screenshotUrl.isBlank()) {

			throw new IllegalArgumentException("Payment screenshot is required");
		}

		payment.setPaymentMethod(request.getPaymentMethod().trim().toUpperCase());

		payment.setPayerName(request.getPayerName());

		payment.setUtrNumber(utr);

		payment.setScreenshotUrl(screenshotUrl);

		payment.setStatus(PaymentStatus.SUBMITTED);

		payment.setSubmittedAt(LocalDateTime.now());

		order.setStatus(OrderStatus.PAYMENT_SUBMITTED);

		orderRepository.save(order);

		paymentRepository.save(payment);

		return convertToResponse(payment);
	}

	// =====================================================
	// USER - GET PAYMENT
	// =====================================================

	@Transactional(readOnly = true)
	public PaymentResponse getMyPayment(String email, Long orderId) {

		User user = findUser(email);

		Payment payment = paymentRepository.findByOrderId(orderId)
				.orElseThrow(() -> new IllegalArgumentException("Payment not found"));

		if (!payment.getOrder().getUser().getId().equals(user.getId())) {

			throw new IllegalArgumentException("You are not allowed to view this payment");
		}

		return convertToResponse(payment);
	}

	// =====================================================
	// ADMIN - GET ALL PAYMENTS
	// =====================================================

	@Transactional(readOnly = true)
	public List<PaymentResponse> getAllPayments() {

		return paymentRepository.findAllByOrderByCreatedAtDesc().stream().map(this::convertToResponse).toList();
	}

	// =====================================================
	// ADMIN - GET PENDING PAYMENTS
	// =====================================================

	@Transactional(readOnly = true)
	public List<PaymentResponse> getSubmittedPayments() {

		return paymentRepository.findByStatusOrderByCreatedAtDesc(PaymentStatus.SUBMITTED).stream()
				.map(this::convertToResponse).toList();
	}

	// =====================================================
	// ADMIN - GET PAYMENT
	// =====================================================

	@Transactional(readOnly = true)
	public PaymentResponse getPaymentById(Long paymentId) {

		Payment payment = findPayment(paymentId);

		return convertToResponse(payment);
	}

	// =====================================================
	// ADMIN - VERIFY / REJECT PAYMENT
	// =====================================================

	public PaymentResponse verifyPayment(Long paymentId, PaymentVerificationRequest request) {

		Payment payment = findPayment(paymentId);

		if (payment.getStatus() == PaymentStatus.VERIFIED) {

			throw new IllegalArgumentException("Payment is already verified");
		}

		if (payment.getStatus() != PaymentStatus.SUBMITTED) {

			throw new IllegalArgumentException("Only submitted payments can be verified");
		}

		Order order = payment.getOrder();

		if (Boolean.TRUE.equals(request.getVerified())) {

			verifyPaymentAndReduceStock(payment, order, request.getRemarks());

		} else {

			rejectPayment(payment, order, request.getRemarks());
		}

		paymentRepository.save(payment);

		orderRepository.save(order);

		return convertToResponse(payment);
	}

	// =====================================================
	// VERIFY PAYMENT + REDUCE STOCK
	// =====================================================

	private void verifyPaymentAndReduceStock(Payment payment, Order order, String remarks) {

		/*
		 * Validate stock again before reducing it.
		 *
		 * This is important because stock may have changed after the order was created.
		 */

		for (OrderItem item : order.getItems()) {

			Card card = item.getCard();

			if (card.getStatus() != CardStatus.ACTIVE) {

				throw new IllegalArgumentException("Card " + card.getCardName() + " is no longer available");
			}

			if (card.getStock() == null || card.getStock() < item.getQuantity()) {

				throw new IllegalArgumentException("Insufficient stock for " + card.getCardName());
			}
		}

		/*
		 * Reduce stock only after payment is successfully verified.
		 */

		for (OrderItem item : order.getItems()) {

			Card card = item.getCard();

			int newStock = card.getStock() - item.getQuantity();

			card.setStock(newStock);

			if (newStock == 0) {

				card.setStatus(CardStatus.OUT_OF_STOCK);
			}
		}

		payment.setStatus(PaymentStatus.VERIFIED);

		payment.setVerifiedAt(LocalDateTime.now());

		payment.setAdminRemarks(remarks);

		order.setStatus(OrderStatus.PROCESSING);

		order.setAdminRemarks(remarks);
	}

	// =====================================================
	// REJECT PAYMENT
	// =====================================================

	private void rejectPayment(Payment payment, Order order, String remarks) {

		payment.setStatus(PaymentStatus.REJECTED);

		payment.setAdminRemarks(remarks);

		order.setStatus(OrderStatus.PAYMENT_REJECTED);

		order.setAdminRemarks(remarks);
	}

	// =====================================================
	// FIND USER
	// =====================================================

	private User findUser(String email) {

		return userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("User not found"));
	}

	// =====================================================
	// FIND PAYMENT
	// =====================================================

	private Payment findPayment(Long paymentId) {

		return paymentRepository.findById(paymentId)
				.orElseThrow(() -> new IllegalArgumentException("Payment not found"));
	}

	// =====================================================
	// CONVERT RESPONSE
	// =====================================================

	private PaymentResponse convertToResponse(Payment payment) {

		Order order = payment.getOrder();

		User user = order.getUser();

		PaymentResponse response = new PaymentResponse(payment.getId(), order.getId(), order.getOrderNumber(), user.getId(), user.getName(),
				user.getEmail(), user.getPhone(), payment.getAmount(), payment.getPaymentMethod(),
				payment.getPayerName(), payment.getUtrNumber(), payment.getScreenshotUrl(), payment.getStatus(),
				payment.getAdminRemarks(), payment.getSubmittedAt(), payment.getVerifiedAt(), payment.getCreatedAt(),
				payment.getUpdatedAt());

		response.setScreenshotViewUrl(cloudinaryService.getSignedViewUrl(payment.getScreenshotUrl()));

		return response;
	}
}