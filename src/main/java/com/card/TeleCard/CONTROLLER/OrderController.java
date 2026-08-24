package com.card.TeleCard.CONTROLLER;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.card.TeleCard.DTO.ORDER.CreateOrderRequest;
import com.card.TeleCard.DTO.ORDER.OrderFulfillmentRequest;
import com.card.TeleCard.DTO.ORDER.OrderResponse;
import com.card.TeleCard.ENTITY.OrderStatus;
import com.card.TeleCard.SERVICE.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // =====================================================
    // USER - CREATE ORDER
    // =====================================================

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(Authentication authentication,
            @Valid @RequestBody(required = false) CreateOrderRequest request) {

        String email = authentication.getName();

        return ResponseEntity.ok(orderService.createOrder(email, request));
    }

    // =====================================================
    // USER - MY ORDERS
    // =====================================================

    @GetMapping("/my")
    public ResponseEntity<List<OrderResponse>> getMyOrders(Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(orderService.getMyOrders(email));
    }

    // =====================================================
    // USER - MY ORDER DETAILS
    // =====================================================

    @GetMapping("/my/{orderId}")
    public ResponseEntity<OrderResponse> getMyOrder(Authentication authentication, @PathVariable Long orderId) {

        String email = authentication.getName();

        return ResponseEntity.ok(orderService.getMyOrder(email, orderId));
    }

    // =====================================================
    // ADMIN - ALL ORDERS
    // =====================================================

    @GetMapping("/admin/all")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {

        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // =====================================================
    // ADMIN - ORDER DETAILS
    // =====================================================

    @GetMapping("/admin/{orderId}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long orderId) {

        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    // =====================================================
    // ADMIN - UPDATE STATUS
    // =====================================================

    @PutMapping("/admin/{orderId}/status")
    public ResponseEntity<OrderResponse> updateStatus(@PathVariable Long orderId, @RequestParam OrderStatus status,
            @RequestParam(required = false) String remarks) {

        return ResponseEntity.ok(orderService.updateStatus(orderId, status, remarks));
    }

    // =====================================================
    // ADMIN - FULFILL ORDER
    // =====================================================

    @PostMapping("/admin/{orderId}/fulfill")
    public ResponseEntity<OrderResponse> fulfillOrder(@PathVariable Long orderId,
            @Valid @RequestBody OrderFulfillmentRequest request) {

        return ResponseEntity.ok(orderService.fulfillOrder(orderId, request));
    }
}
