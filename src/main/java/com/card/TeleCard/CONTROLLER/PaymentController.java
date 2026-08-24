package com.card.TeleCard.CONTROLLER;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.card.TeleCard.DTO.PAYMENT.PaymentResponse;
import com.card.TeleCard.DTO.PAYMENT.PaymentSubmissionRequest;
import com.card.TeleCard.DTO.PAYMENT.PaymentVerificationRequest;
import com.card.TeleCard.SERVICE.CloudinaryService;
import com.card.TeleCard.SERVICE.PaymentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

	private final PaymentService paymentService;

	private final CloudinaryService cloudinaryService;

	public PaymentController(PaymentService paymentService, CloudinaryService cloudinaryService) {

		this.paymentService = paymentService;

		this.cloudinaryService = cloudinaryService;
	}

	// =====================================================
	// USER - CREATE PAYMENT
	// =====================================================

	@PostMapping("/order/{orderId}")
	public ResponseEntity<PaymentResponse> createPayment(Authentication authentication, @PathVariable Long orderId) {

		String email = authentication.getName();

		return ResponseEntity.ok(paymentService.createPayment(email, orderId));
	}

	// =====================================================
	// USER - SUBMIT PAYMENT
	// =====================================================

	@PostMapping(value = "/order/{orderId}/submit", consumes = "multipart/form-data")
	public ResponseEntity<PaymentResponse> submitPayment(Authentication authentication, @PathVariable Long orderId,
			@RequestParam String paymentMethod, @RequestParam(required = false) String payerName,
			@RequestParam String utrNumber, @RequestParam("screenshot") MultipartFile screenshot) {

		String email = authentication.getName();

		PaymentSubmissionRequest request = new PaymentSubmissionRequest();

		request.setPaymentMethod(paymentMethod);
		request.setPayerName(payerName);
		request.setUtrNumber(utrNumber);

		String screenshotPublicId = cloudinaryService.uploadPaymentScreenshot(screenshot);

		return ResponseEntity.ok(paymentService.submitPayment(email, orderId, request, screenshotPublicId));
	}

	// =====================================================
	// USER - GET PAYMENT
	// =====================================================

	@GetMapping("/order/{orderId}")
	public ResponseEntity<PaymentResponse> getMyPayment(Authentication authentication, @PathVariable Long orderId) {

		String email = authentication.getName();

		return ResponseEntity.ok(paymentService.getMyPayment(email, orderId));
	}

	// =====================================================
	// ADMIN - ALL PAYMENTS
	// =====================================================

	@GetMapping("/admin/all")
	public ResponseEntity<List<PaymentResponse>> getAllPayments() {

		return ResponseEntity.ok(paymentService.getAllPayments());
	}

	// =====================================================
	// ADMIN - SUBMITTED PAYMENTS
	// =====================================================

	@GetMapping("/admin/submitted")
	public ResponseEntity<List<PaymentResponse>> getSubmittedPayments() {

		return ResponseEntity.ok(paymentService.getSubmittedPayments());
	}

	// =====================================================
	// ADMIN - PAYMENT DETAILS
	// =====================================================

	@GetMapping("/admin/{paymentId}")
	public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable Long paymentId) {

		return ResponseEntity.ok(paymentService.getPaymentById(paymentId));
	}

	// =====================================================
	// ADMIN - VERIFY / REJECT
	// =====================================================

	@PostMapping("/admin/{paymentId}/verify")
	public ResponseEntity<PaymentResponse> verifyPayment(@PathVariable Long paymentId,
			@Valid @RequestBody PaymentVerificationRequest request) {

		return ResponseEntity.ok(paymentService.verifyPayment(paymentId, request));
	}
}