package com.card.TeleCard.CONTROLLER;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.card.TeleCard.DTO.CARD.CardRequest;
import com.card.TeleCard.DTO.CARD.CardResponse;
import com.card.TeleCard.ENTITY.CardStatus;
import com.card.TeleCard.SERVICE.CardService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cards")
public class CardController {

	private final CardService cardService;

	public CardController(CardService cardService) {

		this.cardService = cardService;
	}

	// =====================================================
	// PUBLIC - LIST / FILTER / SEARCH
	// =====================================================

	@GetMapping
	public ResponseEntity<List<CardResponse>> getCards(@RequestParam(required = false) Long categoryId,
			@RequestParam(required = false) String search) {

		if (search != null && !search.isBlank()) {

			return ResponseEntity.ok(cardService.searchCards(search.trim()));
		}

		if (categoryId != null) {

			return ResponseEntity.ok(cardService.getCardsByCategory(categoryId));
		}

		return ResponseEntity.ok(cardService.getActiveCards());
	}

	// =====================================================
	// PUBLIC - CARD DETAILS
	// =====================================================

	@GetMapping("/{id}")
	public ResponseEntity<CardResponse> getCard(@PathVariable Long id) {

		return ResponseEntity.ok(cardService.getCardById(id));
	}

	// =====================================================
	// ADMIN - ALL CARDS
	// =====================================================

	@GetMapping("/admin/all")
	public ResponseEntity<List<CardResponse>> getAllCards() {

		return ResponseEntity.ok(cardService.getAllCards());
	}

	// =====================================================
	// ADMIN - CREATE
	// =====================================================

	@PostMapping("/admin")
	public ResponseEntity<CardResponse> createCard(@Valid @RequestBody CardRequest request) {

		return ResponseEntity.ok(cardService.createCard(request));
	}

	// =====================================================
	// ADMIN - UPDATE
	// =====================================================

	@PutMapping("/admin/{id}")
	public ResponseEntity<CardResponse> updateCard(@PathVariable Long id, @Valid @RequestBody CardRequest request) {

		return ResponseEntity.ok(cardService.updateCard(id, request));
	}

	// =====================================================
	// ADMIN - SET STATUS
	// =====================================================

	@PutMapping("/admin/{id}/status")
	public ResponseEntity<CardResponse> setStatus(@PathVariable Long id, @RequestParam CardStatus status) {

		return ResponseEntity.ok(cardService.setStatus(id, status));
	}

	// =====================================================
	// ADMIN - DELETE
	// =====================================================

	@DeleteMapping("/admin/{id}")
	public ResponseEntity<?> deleteCard(@PathVariable Long id) {

		cardService.deleteCard(id);

		return ResponseEntity.ok(new MessageResponse(true, "Card deleted successfully"));
	}

	private record MessageResponse(boolean success, String message) {
	}
}
