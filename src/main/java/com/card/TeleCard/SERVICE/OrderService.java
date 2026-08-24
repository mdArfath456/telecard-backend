package com.card.TeleCard.SERVICE;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.card.TeleCard.DTO.ORDER.CreateOrderRequest;
import com.card.TeleCard.DTO.ORDER.OrderFulfillmentRequest;
import com.card.TeleCard.DTO.ORDER.OrderItemResponse;
import com.card.TeleCard.DTO.ORDER.OrderResponse;
import com.card.TeleCard.ENTITY.Card;
import com.card.TeleCard.ENTITY.CardStatus;
import com.card.TeleCard.ENTITY.Cart;
import com.card.TeleCard.ENTITY.CartItem;
import com.card.TeleCard.ENTITY.Order;
import com.card.TeleCard.ENTITY.OrderItem;
import com.card.TeleCard.ENTITY.OrderStatus;
import com.card.TeleCard.ENTITY.User;
import com.card.TeleCard.REPOSITORY.CartRepository;
import com.card.TeleCard.REPOSITORY.OrderRepository;
import com.card.TeleCard.REPOSITORY.UserRepository;

@Service
@Transactional
public class OrderService {

	private final OrderRepository orderRepository;

	private final CartRepository cartRepository;

	private final UserRepository userRepository;

	private final EmailService emailService;

	public OrderService(OrderRepository orderRepository, CartRepository cartRepository, UserRepository userRepository,
			EmailService emailService) {

		this.orderRepository = orderRepository;

		this.cartRepository = cartRepository;

		this.userRepository = userRepository;

		this.emailService = emailService;
	}

	// =====================================================
	// CREATE ORDER FROM CART
	// =====================================================

	public OrderResponse createOrder(String email) {

		return createOrder(email, null);
	}

	/**
	 * Creates an order from selected cart items.
	 *
	 * If request is null or contains no items, the complete cart is ordered for
	 * backward compatibility with the original endpoint.
	 */
	public OrderResponse createOrder(String email, CreateOrderRequest request) {

		User user = findUser(email);

		Cart cart = cartRepository.findByUserId(user.getId())
				.orElseThrow(() -> new IllegalArgumentException("Cart not found"));

		if (cart.getItems().isEmpty()) {
			throw new IllegalArgumentException("Your cart is empty");
		}

		List<SelectedCartItem> selectedItems = resolveSelectedItems(cart, request);

		if (selectedItems.isEmpty()) {
			throw new IllegalArgumentException("No cart items selected");
		}

		Order order = new Order();
		order.setUser(user);
		order.setOrderNumber(generateOrderNumber());
		order.setStatus(OrderStatus.PAYMENT_PENDING);

		BigDecimal totalAmount = BigDecimal.ZERO;

		for (SelectedCartItem selectedItem : selectedItems) {

			CartItem cartItem = selectedItem.cartItem();
			Card card = cartItem.getCard();
			int quantity = selectedItem.quantity();

			validateCard(card, quantity);

			BigDecimal price = card.getPrice();
			BigDecimal subtotal = price.multiply(BigDecimal.valueOf(quantity));

			OrderItem orderItem = new OrderItem();
			orderItem.setCard(card);
			orderItem.setCardName(card.getCardName());
			orderItem.setCardType(card.getCardType());
			orderItem.setCardNetwork(card.getCardNetwork());
			orderItem.setPrice(price);
			orderItem.setQuantity(quantity);
			orderItem.setSubtotal(subtotal);

			order.addItem(orderItem);
			totalAmount = totalAmount.add(subtotal);
		}

		order.setTotalAmount(totalAmount);

		Order savedOrder = orderRepository.save(order);

		// Remove only the items/quantities that were actually ordered.
		for (SelectedCartItem selectedItem : selectedItems) {

			CartItem cartItem = selectedItem.cartItem();

			if (selectedItem.quantity() >= cartItem.getQuantity()) {
				cart.removeItem(cartItem);
			} else {
				cartItem.setQuantity(cartItem.getQuantity() - selectedItem.quantity());
			}
		}

		cartRepository.save(cart);

		return convertToResponse(savedOrder);
	}

	private record SelectedCartItem(CartItem cartItem, int quantity) { }

	private List<SelectedCartItem> resolveSelectedItems(Cart cart, CreateOrderRequest request) {

		// No body / empty body = original all-cart behavior.
		if (request == null || request.getItems() == null || request.getItems().isEmpty()) {
			return cart.getItems().stream().map(item -> new SelectedCartItem(item, item.getQuantity())).toList();
		}

		List<CreateOrderRequest.ItemSelection> selections = request.getItems();
		java.util.Set<Long> selectedIds = new java.util.HashSet<>();

		for (CreateOrderRequest.ItemSelection selection : selections) {

			if (!selectedIds.add(selection.getCartItemId())) {
				throw new IllegalArgumentException(
						"Cart item " + selection.getCartItemId() + " was selected more than once");
			}
		}

		List<SelectedCartItem> selectedItems = new java.util.ArrayList<>();

		for (CreateOrderRequest.ItemSelection selection : selections) {

			CartItem cartItem = cart.getItems().stream()
					.filter(item -> item.getId().equals(selection.getCartItemId()))
					.findFirst()
					.orElseThrow(() -> new IllegalArgumentException(
							"Cart item " + selection.getCartItemId() + " does not belong to your cart"));

			if (selection.getQuantity() > cartItem.getQuantity()) {
				throw new IllegalArgumentException("Requested quantity for cart item " + cartItem.getId()
						+ " exceeds the quantity in your cart");
			}

			// Keep the original managed cart item and store the requested quantity
			// separately so the cart is changed only after the order is saved.
			selectedItems.add(new SelectedCartItem(cartItem, selection.getQuantity()));
		}

		return selectedItems;
	}

	// =====================================================
	// GET USER ORDERS
	// =====================================================

	@Transactional(readOnly = true)
	public List<OrderResponse> getMyOrders(String email) {

		User user = findUser(email);

		return orderRepository.findByUserIdOrderByCreatedAtDesc(user.getId()).stream().map(this::convertToResponse)
				.toList();
	}

	// =====================================================
	// GET USER ORDER
	// =====================================================

	@Transactional(readOnly = true)
	public OrderResponse getMyOrder(String email, Long orderId) {

		User user = findUser(email);

		Order order = orderRepository.findByIdAndUserId(orderId, user.getId())
				.orElseThrow(() -> new IllegalArgumentException("Order not found"));

		return convertToResponse(order);
	}

	// =====================================================
	// ADMIN - GET ALL ORDERS
	// =====================================================

	@Transactional(readOnly = true)
	public List<OrderResponse> getAllOrders() {

		return orderRepository.findAllByOrderByCreatedAtDesc().stream().map(this::convertToResponse).toList();
	}

	// =====================================================
	// ADMIN - GET ORDER
	// =====================================================

	@Transactional(readOnly = true)
	public OrderResponse getOrderById(Long orderId) {

		Order order = findOrder(orderId);

		return convertToResponse(order);
	}

	// =====================================================
	// ADMIN - UPDATE ORDER STATUS
	// =====================================================

	public OrderResponse updateStatus(Long orderId, OrderStatus status, String remarks) {

		Order order = findOrder(orderId);

		order.setStatus(status);

		if (remarks != null && !remarks.trim().isEmpty()) {

			order.setAdminRemarks(remarks.trim());
		}

		orderRepository.save(order);

		return convertToResponse(order);
	}

	// =====================================================
	// ADMIN - FULFILL ORDER (ASSIGN CARD DETAILS + EMAIL)
	// =====================================================

	public OrderResponse fulfillOrder(Long orderId, OrderFulfillmentRequest request) {

		Order order = findOrder(orderId);

		if (order.getStatus() != OrderStatus.PROCESSING) {

			throw new IllegalArgumentException("Only orders in PROCESSING status can be fulfilled");
		}

		for (OrderFulfillmentRequest.ItemFulfillment fulfillment : request.getItems()) {

			OrderItem item = order.getItems().stream()
					.filter(i -> i.getId().equals(fulfillment.getOrderItemId()))
					.findFirst()
					.orElseThrow(() -> new IllegalArgumentException(
							"Order item " + fulfillment.getOrderItemId() + " does not belong to this order"));

			item.setCardDetails(fulfillment.getCardDetails().trim());
		}

		boolean allItemsFilled = order.getItems().stream()
				.allMatch(i -> i.getCardDetails() != null && !i.getCardDetails().isBlank());

		if (!allItemsFilled) {

			throw new IllegalArgumentException("Card details must be provided for every item before completing the order");
		}

		order.setStatus(OrderStatus.COMPLETED);

		if (request.getRemarks() != null && !request.getRemarks().isBlank()) {

			order.setAdminRemarks(request.getRemarks().trim());
		}

		Order savedOrder = orderRepository.save(order);

		emailService.sendCardFulfillmentEmail(savedOrder);

		return convertToResponse(savedOrder);
	}

	// =====================================================
	// FIND USER
	// =====================================================

	private User findUser(String email) {

		return userRepository.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("User not found"));
	}

	// =====================================================
	// FIND ORDER
	// =====================================================

	private Order findOrder(Long orderId) {

		return orderRepository.findById(orderId).orElseThrow(() -> new IllegalArgumentException("Order not found"));
	}

	// =====================================================
	// VALIDATE CART
	// =====================================================

	private void validateCart(Cart cart) {

		for (CartItem item : cart.getItems()) {

			validateCard(item.getCard(), item.getQuantity());
		}
	}

	// =====================================================
	// VALIDATE CARD
	// =====================================================

	private void validateCard(Card card, int quantity) {

		if (card.getStatus() != CardStatus.ACTIVE) {

			throw new IllegalArgumentException("Card " + card.getCardName() + " is currently unavailable");
		}

		if (card.getStock() == null || card.getStock() <= 0) {

			throw new IllegalArgumentException("Card " + card.getCardName() + " is out of stock");
		}

		if (quantity > card.getStock()) {

			throw new IllegalArgumentException(
					"Only " + card.getStock() + " " + card.getCardName() + " card(s) available");
		}
	}

	// =====================================================
	// GENERATE ORDER NUMBER
	// =====================================================

	private String generateOrderNumber() {

		String date = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);

		long nextId = orderRepository.count() + 1;

		return String.format("TC-%s-%06d", date, nextId);
	}

	// =====================================================
	// CONVERT ORDER
	// =====================================================

	private OrderResponse convertToResponse(Order order) {

		User user = order.getUser();

		List<OrderItemResponse> items = order.getItems().stream().map(this::convertItem).toList();

		return new OrderResponse(order.getId(), order.getOrderNumber(), user.getId(), user.getName(), user.getEmail(),
				user.getPhone(), order.getTotalAmount(), order.getStatus(), order.getAdminRemarks(), items,
				order.getCreatedAt(), order.getUpdatedAt());
	}

	// =====================================================
	// CONVERT ORDER ITEM
	// =====================================================

	private OrderItemResponse convertItem(OrderItem item) {

		return new OrderItemResponse(item.getId(), item.getCard().getId(), item.getCardName(), item.getCardType(),
				item.getCardNetwork(), item.getPrice(), item.getQuantity(), item.getSubtotal(), item.getCardDetails());
	}
}