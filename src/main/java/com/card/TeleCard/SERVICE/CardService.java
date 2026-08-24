package com.card.TeleCard.SERVICE;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.card.TeleCard.DTO.CARD.CardRequest;
import com.card.TeleCard.DTO.CARD.CardResponse;
import com.card.TeleCard.ENTITY.Card;
import com.card.TeleCard.ENTITY.CardStatus;
import com.card.TeleCard.ENTITY.Category;
import com.card.TeleCard.REPOSITORY.CardRepository;
import com.card.TeleCard.REPOSITORY.CategoryRepository;

@Service
@Transactional
public class CardService {

	private final CardRepository cardRepository;

	private final CategoryRepository categoryRepository;

	public CardService(CardRepository cardRepository, CategoryRepository categoryRepository) {

		this.cardRepository = cardRepository;

		this.categoryRepository = categoryRepository;
	}

	// =====================================================
	// PUBLIC - ACTIVE CARDS
	// =====================================================

	@Transactional(readOnly = true)
	public List<CardResponse> getActiveCards() {

		return cardRepository.findByStatus(CardStatus.ACTIVE).stream().map(this::convertToResponse).toList();
	}

	// =====================================================
	// PUBLIC - CARDS BY CATEGORY
	// =====================================================

	@Transactional(readOnly = true)
	public List<CardResponse> getCardsByCategory(Long categoryId) {

		return cardRepository.findByCategoryId(categoryId).stream()
				.filter(card -> card.getStatus() == CardStatus.ACTIVE)
				.map(this::convertToResponse).toList();
	}

	// =====================================================
	// PUBLIC - SEARCH ACTIVE CARDS BY NAME
	// =====================================================

	@Transactional(readOnly = true)
	public List<CardResponse> searchCards(String name) {

		return cardRepository.findByStatusAndCardNameContainingIgnoreCase(CardStatus.ACTIVE, name).stream()
				.map(this::convertToResponse).toList();
	}

	// =====================================================
	// PUBLIC - CARD BY ID
	// =====================================================

	@Transactional(readOnly = true)
	public CardResponse getCardById(Long id) {

		return convertToResponse(findCard(id));
	}

	// =====================================================
	// ADMIN - ALL CARDS
	// =====================================================

	@Transactional(readOnly = true)
	public List<CardResponse> getAllCards() {

		return cardRepository.findAll().stream().map(this::convertToResponse).toList();
	}

	// =====================================================
	// ADMIN - CREATE CARD
	// =====================================================

	public CardResponse createCard(CardRequest request) {

		Category category = findCategory(request.getCategoryId());

		Card card = new Card();

		applyRequest(card, request, category);

		return convertToResponse(cardRepository.save(card));
	}

	// =====================================================
	// ADMIN - UPDATE CARD
	// =====================================================

	public CardResponse updateCard(Long id, CardRequest request) {

		Card card = findCard(id);

		Category category = findCategory(request.getCategoryId());

		applyRequest(card, request, category);

		return convertToResponse(cardRepository.save(card));
	}

	// =====================================================
	// ADMIN - SET STATUS
	// =====================================================

	public CardResponse setStatus(Long id, CardStatus status) {

		Card card = findCard(id);

		card.setStatus(status);

		return convertToResponse(cardRepository.save(card));
	}

	// =====================================================
	// ADMIN - DELETE CARD
	// =====================================================

	public void deleteCard(Long id) {

		Card card = findCard(id);

		cardRepository.delete(card);
	}

	// =====================================================
	// APPLY REQUEST TO ENTITY
	// =====================================================

	private void applyRequest(Card card, CardRequest request, Category category) {

		card.setCardName(request.getCardName().trim());
		card.setCardType(request.getCardType().trim());
		card.setCardNetwork(request.getCardNetwork().trim());
		card.setValidity(request.getValidity());
		card.setPrice(request.getJoiningFee());
		card.setAnnualFee(request.getAnnualFee());
		card.setInterestRate(request.getInterestRate());
		card.setCreditLimit(request.getCreditLimit());
		card.setCashWithdrawalLimit(request.getCashWithdrawalLimit());
		card.setRewards(request.getRewards());
		card.setBenefits(request.getBenefits());
		card.setEligibility(request.getEligibility());
		card.setDescription(request.getDescription());
		card.setImageUrl(request.getImageUrl());
		card.setStock(request.getStock());
		card.setCategory(category);

		if (card.getStatus() == null) {

			card.setStatus(CardStatus.ACTIVE);
		}
	}

	// =====================================================
	// FIND CARD
	// =====================================================

	private Card findCard(Long id) {

		return cardRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Card not found with id: " + id));
	}

	// =====================================================
	// FIND CATEGORY
	// =====================================================

	private Category findCategory(Long categoryId) {

		return categoryRepository.findById(categoryId)
				.orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + categoryId));
	}

	// =====================================================
	// CONVERT
	// =====================================================

	private CardResponse convertToResponse(Card card) {

		Category category = card.getCategory();

		return new CardResponse(card.getId(), card.getCardName(), card.getCardType(), card.getCardNetwork(),
				card.getValidity(), card.getPrice(), card.getAnnualFee(), card.getInterestRate(),
				card.getCreditLimit(), card.getCashWithdrawalLimit(), card.getRewards(), card.getBenefits(),
				card.getEligibility(), card.getDescription(), card.getImageUrl(), card.getStock(), card.getStatus(),
				category != null ? category.getId() : null, category != null ? category.getName() : null,
				card.getCreatedAt());
	}
}
