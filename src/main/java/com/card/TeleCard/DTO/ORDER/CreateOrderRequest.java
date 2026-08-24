package com.card.TeleCard.DTO.ORDER;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateOrderRequest {

	/**
	 * Selected cart items to convert into an order.
	 *
	 * If the request body is omitted or items is empty, the entire cart is ordered
	 * for backward compatibility with the original API.
	 */
	@Valid
	private List<ItemSelection> items = new ArrayList<>();

	@Getter
	@Setter
	@NoArgsConstructor
	public static class ItemSelection {

		@NotNull(message = "cartItemId is required")
		private Long cartItemId;

		@NotNull(message = "quantity is required")
		@Positive(message = "quantity must be greater than zero")
		private Integer quantity;

		public Long getCartItemId() {
			return cartItemId;
		}

		public void setCartItemId(Long cartItemId) {
			this.cartItemId = cartItemId;
		}

		public Integer getQuantity() {
			return quantity;
		}

		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}

	}

	public List<ItemSelection> getItems() {
		return items;
	}

	public void setItems(List<ItemSelection> items) {
		this.items = items;
	}

}
