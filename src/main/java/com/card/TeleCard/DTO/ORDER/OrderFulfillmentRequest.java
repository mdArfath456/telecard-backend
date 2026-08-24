package com.card.TeleCard.DTO.ORDER;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrderFulfillmentRequest {

	@NotEmpty(message = "At least one item's card details are required")
	@Valid
	private List<ItemFulfillment> items;

	private String remarks;

	public List<ItemFulfillment> getItems() {
		return items;
	}

	public void setItems(List<ItemFulfillment> items) {
		this.items = items;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Getter
	@Setter
	@NoArgsConstructor
	public static class ItemFulfillment {

		@NotNull(message = "orderItemId is required")
		private Long orderItemId;

		@NotBlank(message = "Card details are required")
		private String cardDetails;

		public Long getOrderItemId() {
			return orderItemId;
		}

		public void setOrderItemId(Long orderItemId) {
			this.orderItemId = orderItemId;
		}

		public String getCardDetails() {
			return cardDetails;
		}

		public void setCardDetails(String cardDetails) {
			this.cardDetails = cardDetails;
		}
	}
}
