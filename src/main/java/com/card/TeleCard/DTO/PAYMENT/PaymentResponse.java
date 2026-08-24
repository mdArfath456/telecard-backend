package com.card.TeleCard.DTO.PAYMENT;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.card.TeleCard.ENTITY.PaymentStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaymentResponse {

	private Long id;

	private Long orderId;

	private String orderNumber;

	private Long userId;

	private String userName;

	private String userEmail;

	private String userPhone;

	private BigDecimal amount;

	private String paymentMethod;

	private String payerName;

	private String utrNumber;

	private String screenshotUrl;

	private PaymentStatus status;

	private String adminRemarks;

	private LocalDateTime submittedAt;

	private LocalDateTime verifiedAt;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

	private String screenshotViewUrl;

	public PaymentResponse(Long id, Long orderId, String orderNumber, Long userId, String userName, String userEmail,
			String userPhone, BigDecimal amount, String paymentMethod, String payerName, String utrNumber,
			String screenshotUrl, PaymentStatus status, String adminRemarks, LocalDateTime submittedAt,
			LocalDateTime verifiedAt, LocalDateTime createdAt, LocalDateTime updatedAt) {

		this.id = id;
		this.orderId = orderId;
		this.orderNumber = orderNumber;
		this.userId = userId;
		this.userName = userName;
		this.userEmail = userEmail;
		this.userPhone = userPhone;
		this.amount = amount;
		this.paymentMethod = paymentMethod;
		this.payerName = payerName;
		this.utrNumber = utrNumber;
		this.screenshotUrl = screenshotUrl;
		this.status = status;
		this.adminRemarks = adminRemarks;
		this.submittedAt = submittedAt;
		this.verifiedAt = verifiedAt;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getUserPhone() {
		return userPhone;
	}

	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public String getUtrNumber() {
		return utrNumber;
	}

	public void setUtrNumber(String utrNumber) {
		this.utrNumber = utrNumber;
	}

	public String getScreenshotUrl() {
		return screenshotUrl;
	}

	public void setScreenshotUrl(String screenshotUrl) {
		this.screenshotUrl = screenshotUrl;
	}

	public PaymentStatus getStatus() {
		return status;
	}

	public void setStatus(PaymentStatus status) {
		this.status = status;
	}

	public String getAdminRemarks() {
		return adminRemarks;
	}

	public void setAdminRemarks(String adminRemarks) {
		this.adminRemarks = adminRemarks;
	}

	public LocalDateTime getSubmittedAt() {
		return submittedAt;
	}

	public void setSubmittedAt(LocalDateTime submittedAt) {
		this.submittedAt = submittedAt;
	}

	public LocalDateTime getVerifiedAt() {
		return verifiedAt;
	}

	public void setVerifiedAt(LocalDateTime verifiedAt) {
		this.verifiedAt = verifiedAt;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getScreenshotViewUrl() {
		return screenshotViewUrl;
	}

	public void setScreenshotViewUrl(String screenshotViewUrl) {
		this.screenshotViewUrl = screenshotViewUrl;
	}

}