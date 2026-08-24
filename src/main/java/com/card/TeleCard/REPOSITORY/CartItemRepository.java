package com.card.TeleCard.REPOSITORY;

import com.card.TeleCard.ENTITY.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

	Optional<CartItem> findByCartIdAndCardId(Long cartId, Long cardId);

	Optional<CartItem> findByIdAndCartId(Long itemId, Long cartId);
}