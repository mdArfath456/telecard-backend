package com.card.TeleCard.DTO.ORDER;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OrderItemResponse {

	private Long id;

	private Long cardId;

	private String cardName;

	private String cardType;

	private String cardNetwork;

	private BigDecimal price;

	private Integer quantity;

	private BigDecimal subtotal;

	private String cardDetails;

	public OrderItemResponse(Long id, Long cardId, String cardName, String cardType, String cardNetwork,
			BigDecimal price, Integer quantity, BigDecimal subtotal, String cardDetails) {

		this.id = id;
		this.cardId = cardId;
		this.cardName = cardName;
		this.cardType = cardType;
		this.cardNetwork = cardNetwork;
		this.price = price;
		this.quantity = quantity;
		this.subtotal = subtotal;
		this.cardDetails = cardDetails;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getCardId() {
		return cardId;
	}

	public void setCardId(Long cardId) {
		this.cardId = cardId;
	}

	public String getCardName() {
		return cardName;
	}

	public void setCardName(String cardName) {
		this.cardName = cardName;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getCardNetwork() {
		return cardNetwork;
	}

	public void setCardNetwork(String cardNetwork) {
		this.cardNetwork = cardNetwork;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

	public String getCardDetails() {
		return cardDetails;
	}

	public void setCardDetails(String cardDetails) {
		this.cardDetails = cardDetails;
	}

}