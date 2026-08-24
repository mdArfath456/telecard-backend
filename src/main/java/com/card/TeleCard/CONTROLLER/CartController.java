package com.card.TeleCard.CONTROLLER;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.card.TeleCard.DTO.CART.AddToCartRequest;
import com.card.TeleCard.DTO.CART.CartResponse;
import com.card.TeleCard.DTO.CART.UpdateCartRequest;
import com.card.TeleCard.SERVICE.CartService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
public class CartController {

	private final CartService cartService;

	public CartController(CartService cartService) {
		this.cartService = cartService;
	}

	// =====================================================
	// GET CART
	// =====================================================

	@GetMapping
	public ResponseEntity<CartResponse> getCart(Authentication authentication) {

		String email = authentication.getName();

		return ResponseEntity.ok(cartService.getCart(email));
	}

	// =====================================================
	// ADD CARD TO CART
	// =====================================================

	@PostMapping("/add")
	public ResponseEntity<CartResponse> addToCart(Authentication authentication,
			@Valid @RequestBody AddToCartRequest request) {

		String email = authentication.getName();

		return ResponseEntity.ok(cartService.addToCart(email, request));
	}

	// =====================================================
	// UPDATE QUANTITY
	// =====================================================

	@PutMapping("/item/{itemId}")
	public ResponseEntity<CartResponse> updateQuantity(Authentication authentication, @PathVariable Long itemId,
			@Valid @RequestBody UpdateCartRequest request) {

		String email = authentication.getName();

		return ResponseEntity.ok(cartService.updateQuantity(email, itemId, request));
	}

	// =====================================================
	// INCREASE QUANTITY
	// =====================================================

	@PutMapping("/item/{itemId}/increase")
	public ResponseEntity<CartResponse> increaseQuantity(Authentication authentication, @PathVariable Long itemId) {

		String email = authentication.getName();

		return ResponseEntity.ok(cartService.increaseQuantity(email, itemId));
	}

	// =====================================================
	// DECREASE QUANTITY
	// =====================================================

	@PutMapping("/item/{itemId}/decrease")
	public ResponseEntity<CartResponse> decreaseQuantity(Authentication authentication, @PathVariable Long itemId) {

		String email = authentication.getName();

		return ResponseEntity.ok(cartService.decreaseQuantity(email, itemId));
	}

	// =====================================================
	// REMOVE ITEM
	// =====================================================

	@DeleteMapping("/item/{itemId}")
	public ResponseEntity<CartResponse> removeItem(Authentication authentication, @PathVariable Long itemId) {

		String email = authentication.getName();

		return ResponseEntity.ok(cartService.removeItem(email, itemId));
	}

	// =====================================================
	// CLEAR CART
	// =====================================================

	@DeleteMapping("/clear")
	public ResponseEntity<MessageResponse> clearCart(Authentication authentication) {

		String email = authentication.getName();

		cartService.clearCart(email);

		return ResponseEntity.ok(new MessageResponse(true, "Cart cleared successfully"));
	}

	private record MessageResponse(boolean success, String message) {
	}
}