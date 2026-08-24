package com.card.TeleCard.DTO.CARD;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CardRequest {

	@NotBlank(message = "Card name is required")
	private String cardName;

	@NotBlank(message = "Card type is required")
	private String cardType;

	@NotBlank(message = "Card network is required")
	private String cardNetwork;

	private String validity;

	@NotNull(message = "Joining fee is required")
	@DecimalMin(value = "0.00", message = "Joining fee cannot be negative")
	private BigDecimal joiningFee;

	@DecimalMin(value = "0.00", message = "Annual fee cannot be negative")
	private BigDecimal annualFee;

	@DecimalMin(value = "0.00", message = "Interest rate cannot be negative")
	private BigDecimal interestRate;

	@DecimalMin(value = "0.00", message = "Credit limit cannot be negative")
	private BigDecimal creditLimit;

	@DecimalMin(value = "0.00", message = "Cash withdrawal limit cannot be negative")
	private BigDecimal cashWithdrawalLimit;

	private String rewards;

	private String benefits;

	private String eligibility;

	private String description;

	private String imageUrl;

	@NotNull(message = "Stock is required")
	@Min(value = 0, message = "Stock cannot be negative")
	private Integer stock;

	@NotNull(message = "Category is required")
	private Long categoryId;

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

	public BigDecimal getJoiningFee() {
		return joiningFee;
	}

	public void setJoiningFee(BigDecimal joiningFee) {
		this.joiningFee = joiningFee;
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

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

}