package com.card.TeleCard.DTO.ORDER;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.card.TeleCard.ENTITY.OrderStatus;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrderResponse {

	private Long id;

	private String orderNumber;

	private Long userId;

	private String userName;

	private String userEmail;

	private String userPhone;

	private BigDecimal totalAmount;

	private OrderStatus status;

	private String adminRemarks;

	private List<OrderItemResponse> items;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

	public OrderResponse(Long id, String orderNumber, Long userId, String userName, String userEmail, String userPhone,
			BigDecimal totalAmount, OrderStatus status, String adminRemarks, List<OrderItemResponse> items,
			LocalDateTime createdAt, LocalDateTime updatedAt) {

		this.id = id;
		this.orderNumber = orderNumber;
		this.userId = userId;
		this.userName = userName;
		this.userEmail = userEmail;
		this.userPhone = userPhone;
		this.totalAmount = totalAmount;
		this.status = status;
		this.adminRemarks = adminRemarks;
		this.items = items;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public String getAdminRemarks() {
		return adminRemarks;
	}

	public void setAdminRemarks(String adminRemarks) {
		this.adminRemarks = adminRemarks;
	}

	public List<OrderItemResponse> getItems() {
		return items;
	}

	public void setItems(List<OrderItemResponse> items) {
		this.items = items;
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

}