package com.card.TeleCard.DTO.CART;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class CartResponse {

	private Long cartId;

	private Long userId;

	private List<CartItemResponse> items;

	private Integer totalItems;

	private BigDecimal totalAmount;

	public CartResponse(Long cartId, Long userId, List<CartItemResponse> items, Integer totalItems,
			BigDecimal totalAmount) {

		this.cartId = cartId;
		this.userId = userId;
		this.items = items;
		this.totalItems = totalItems;
		this.totalAmount = totalAmount;
	}

	public Long getCartId() {
		return cartId;
	}

	public void setCartId(Long cartId) {
		this.cartId = cartId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public List<CartItemResponse> getItems() {
		return items;
	}

	public void setItems(List<CartItemResponse> items) {
		this.items = items;
	}

	public Integer getTotalItems() {
		return totalItems;
	}

	public void setTotalItems(Integer totalItems) {
		this.totalItems = totalItems;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
}
