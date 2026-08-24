package com.card.TeleCard.DTO.CARD;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.card.TeleCard.ENTITY.CardStatus;

public class CardResponse {

	private Long id;

	private String cardName;

	private String cardType;

	private String cardNetwork;

	private String validity;

	private BigDecimal price;

	private BigDecimal annualFee;

	private BigDecimal interestRate;

	private BigDecimal creditLimit;

	private BigDecimal cashWithdrawalLimit;

	private String rewards;

	private String benefits;

	private String eligibility;

	private String description;

	private String imageUrl;

	private Integer stock;

	private CardStatus status;

	private Long categoryId;

	private String categoryName;

	private LocalDateTime createdAt;

	public CardResponse(Long id, String cardName, String cardType, String cardNetwork, String validity,
			BigDecimal price, BigDecimal annualFee, BigDecimal interestRate, BigDecimal creditLimit,
			BigDecimal cashWithdrawalLimit, String rewards, String benefits, String eligibility, String description,
			String imageUrl, Integer stock, CardStatus status, Long categoryId, String categoryName,
			LocalDateTime createdAt) {

		this.id = id;
		this.cardName = cardName;
		this.cardType = cardType;
		this.cardNetwork = cardNetwork;
		this.validity = validity;
		this.price = price;
		this.annualFee = annualFee;
		this.interestRate = interestRate;
		this.creditLimit = creditLimit;
		this.cashWithdrawalLimit = cashWithdrawalLimit;
		this.rewards = rewards;
		this.benefits = benefits;
		this.eligibility = eligibility;
		this.description = description;
		this.imageUrl = imageUrl;
		this.stock = stock;
		this.status = status;
		this.categoryId = categoryId;
		this.categoryName = categoryName;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getValidity() {
		return validity;
	}

	public void setValidity(String validity) {
		this.validity = validity;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public BigDecimal getAnnualFee() {
		return annualFee;
	}

	public void setAnnualFee(BigDecimal annualFee) {
		this.annualFee = annualFee;
	}

	public BigDecimal getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(BigDecimal interestRate) {
		this.interestRate = interestRate;
	}

	public BigDecimal getCreditLimit() {
		return creditLimit;
	}

	public void setCreditLimit(BigDecimal creditLimit) {
		this.creditLimit = creditLimit;
	}

	public BigDecimal getCashWithdrawalLimit() {
		return cashWithdrawalLimit;
	}

	public void setCashWithdrawalLimit(BigDecimal cashWithdrawalLimit) {
		this.cashWithdrawalLimit = cashWithdrawalLimit;
	}

	public String getRewards() {
		return rewards;
	}

	public void setRewards(String rewards) {
		this.rewards = rewards;
	}

	public String getBenefits() {
		return benefits;
	}

	public void setBenefits(String benefits) {
		this.benefits = benefits;
	}

	public String getEligibility() {
		return eligibility;
	}

	public void setEligibility(String eligibility) {
		this.eligibility = eligibility;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public CardStatus getStatus() {
		return status;
	}

	public void setStatus(CardStatus status) {
		this.status = status;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}
