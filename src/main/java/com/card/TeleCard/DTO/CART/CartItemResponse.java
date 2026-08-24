package com.card.TeleCard.DTO.CART;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class CartItemResponse {

	private Long cartItemId;

	private Long cardId;

	private String cardName;

	private String cardType;

	private String cardNetwork;

	private String imageUrl;

	private Integer quantity;

	private BigDecimal price;

	private BigDecimal subtotal;

	public CartItemResponse(Long cartItemId, Long cardId, String cardName, String cardType, String cardNetwork,
			String imageUrl, Integer quantity, BigDecimal price, BigDecimal subtotal) {

		this.cartItemId = cartItemId;
		this.cardId = cardId;
		this.cardName = cardName;
		this.cardType = cardType;
		this.cardNetwork = cardNetwork;
		this.imageUrl = imageUrl;
		this.quantity = quantity;
		this.price = price;
		this.subtotal = subtotal;
	}

	public Long getCartItemId() {
		return cartItemId;
	}

	public void setCartItemId(Long cartItemId) {
		this.cartItemId = cartItemId;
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

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

}