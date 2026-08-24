package com.card.TeleCard.SERVICE;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.card.TeleCard.DTO.CART.AddToCartRequest;
import com.card.TeleCard.DTO.CART.CartItemResponse;
import com.card.TeleCard.DTO.CART.CartResponse;
import com.card.TeleCard.DTO.CART.UpdateCartRequest;
import com.card.TeleCard.ENTITY.Card;
import com.card.TeleCard.ENTITY.CardStatus;
import com.card.TeleCard.ENTITY.Cart;
import com.card.TeleCard.ENTITY.CartItem;
import com.card.TeleCard.ENTITY.User;
import com.card.TeleCard.REPOSITORY.CardRepository;
import com.card.TeleCard.REPOSITORY.CartItemRepository;
import com.card.TeleCard.REPOSITORY.CartRepository;
import com.card.TeleCard.REPOSITORY.UserRepository;

@Service
@Transactional
public class CartService {

	private final CartRepository cartRepository;

	private final CartItemRepository cartItemRepository;

	private final CardRepository cardRepository;

	private final UserRepository userRepository;

	public CartService(CartRepository cartRepository, CartItemRepository cartItemRepository,
			CardRepository cardRepository, UserRepository userRepository) {
		this.cartRepository = cartRepository;
		this.cartItemRepository = cartItemRepository;
		this.cardRepository = cardRepository;
		this.userRepository = userRepository;
	}

	// =====================================================
	// GET CART
	// =====================================================

	@Transactional
	public CartResponse getCart(String email) {

		User user = findUser(email);

		Cart cart = cartRepository.findByUserId(user.getId()).orElseGet(() -> createCart(user));

		return convertToResponse(cart);
	}

	// =====================================================
	// ADD CARD TO CART
	// =====================================================

	public CartResponse addToCart(String email, AddToCartRequest request) {

		User user = findUser(email);

		Card card = findCard(request.getCardId());

		validateCard(card);

		Cart cart = cartRepository.findByUserId(user.getId()).orElseGet(() -> createCart(user));

		CartItem existingItem = cartItemRepository.findByCartIdAndCardId(cart.getId(), card.getId()).orElse(null);

		int requestedQuantity = request.getQuantity();

		if (existingItem != null) {

			int newQuantity = existingItem.getQuantity() + requestedQuantity;

			validateStock(card, newQuantity);

			existingItem.setQuantity(newQuantity);

			existingItem.setPrice(card.getPrice());

			cartItemRepository.save(existingItem);

		} else {

			validateStock(card, requestedQuantity);

			CartItem item = new CartItem();

			item.setCart(cart);
			item.setCard(card);
			item.setQuantity(requestedQuantity);
			item.setPrice(card.getPrice());

			cart.addItem(item);

			cartItemRepository.save(item);
		}

		return convertToResponse(cart);
	}

	// =====================================================
	// UPDATE QUANTITY
	// =====================================================

	public CartResponse updateQuantity(String email, Long itemId, UpdateCartRequest request) {

		User user = findUser(email);

		Cart cart = findCart(user.getId());

		CartItem item = cartItemRepository.findByIdAndCartId(itemId, cart.getId())
				.orElseThrow(() -> new IllegalArgumentException("Cart item not found"));

		Card card = item.getCard();

		validateCard(card);

		validateStock(card, request.getQuantity());

		item.setQuantity(request.getQuantity());

		item.setPrice(card.getPrice());

		cartItemRepository.save(item);

		return convertToResponse(cart);
	}

	// =====================================================
	// INCREASE QUANTITY
	// =====================================================

	public CartResponse increaseQuantity(String email, Long itemId) {

		User user = findUser(email);

		Cart cart = findCart(user.getId());

		CartItem item = findCartItem(itemId, cart.getId());

		Card card = item.getCard();

		validateCard(card);

		int newQuantity = item.getQuantity() + 1;

		validateStock(card, newQuantity);

		item.setQuantity(newQuantity);

		item.setPrice(card.getPrice());

		cartItemRepository.save(item);

		return convertToResponse(cart);
	}

	// =====================================================
	// DECREASE QUANTITY
	// =====================================================

	public CartResponse decreaseQuantity(String email, Long itemId) {

		User user = findUser(email);

		Cart cart = findCart(user.getId());

		CartItem item = findCartItem(itemId, cart.getId());

		int newQuantity = item.getQuantity() - 1;

		if (newQuantity <= 0) {

			cart.removeItem(item);

			cartItemRepository.delete(item);

		} else {

			item.setQuantity(newQuantity);

			cartItemRepository.save(item);
		}

		return convertToResponse(cart);
	}

	// =====================================================
	// REMOVE ITEM
	// =====================================================

	public CartResponse removeItem(String email, Long itemId) {

		User user = findUser(email);

		Cart cart = findCart(user.getId());

		CartItem item = findCartItem(itemId, cart.getId());

		cart.removeItem(item);

		cartItemRepository.delete(item);

		return convertToResponse(cart);
	}

	// =====================================================
	// CLEAR CART
	// =====================================================

	public void clearCart(String email) {

		User user = findUser(email);

		Cart cart = findCart(user.getId());

		cart.getItems().clear();

		cartRepository.save(cart);
	}

	// =====================================================
	// FIND USER
	// =====================================================

	private User findUser(String email) {

		return userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("User not found"));
	}

	// =====================================================
	// FIND CARD
	// =====================================================

	private Card findCard(Long cardId) {

		return cardRepository.findById(cardId).orElseThrow(() -> new IllegalArgumentException("Card not found"));
	}

	// =====================================================
	// FIND CART
	// =====================================================

	private Cart findCart(Long userId) {

		return cartRepository.findByUserId(userId).orElseThrow(() -> new IllegalArgumentException("Cart not found"));
	}

	// =====================================================
	// FIND CART ITEM
	// =====================================================

	private CartItem findCartItem(Long itemId, Long cartId) {

		return cartItemRepository.findByIdAndCartId(itemId, cartId)
				.orElseThrow(() -> new IllegalArgumentException("Cart item not found"));
	}

	// =====================================================
	// CREATE CART
	// =====================================================

	private Cart createCart(User user) {

		Cart cart = new Cart();

		cart.setUser(user);

		return cartRepository.save(cart);
	}

	// =====================================================
	// VALIDATE CARD
	// =====================================================

	private void validateCard(Card card) {

		if (card.getStatus() != CardStatus.ACTIVE) {

			throw new IllegalArgumentException("This card is currently unavailable");
		}

		if (card.getStock() == null || card.getStock() <= 0) {

			throw new IllegalArgumentException("This card is out of stock");
		}
	}

	// =====================================================
	// VALIDATE STOCK
	// =====================================================

	private void validateStock(Card card, int quantity) {

		if (quantity > card.getStock()) {

			throw new IllegalArgumentException("Only " + card.getStock() + " card(s) available");
		}
	}

	// =====================================================
	// CONVERT CART RESPONSE
	// =====================================================

	private CartResponse convertToResponse(Cart cart) {

		List<CartItemResponse> items = cart.getItems().stream().map(this::convertItem).toList();

		int totalItems = items.stream().mapToInt(CartItemResponse::getQuantity).sum();

		BigDecimal totalAmount = items.stream().map(CartItemResponse::getSubtotal).reduce(BigDecimal.ZERO,
				BigDecimal::add);

		return new CartResponse(cart.getId(), cart.getUser().getId(), items, totalItems, totalAmount);
	}

	// =====================================================
	// CONVERT CART ITEM
	// =====================================================

	private CartItemResponse convertItem(CartItem item) {

		BigDecimal subtotal = item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));

		Card card = item.getCard();

		return new CartItemResponse(item.getId(), card.getId(), card.getCardName(), card.getCardType(),
				card.getCardNetwork(), card.getImageUrl(), item.getQuantity(), item.getPrice(), subtotal);
	}
}