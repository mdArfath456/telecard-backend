package com.card.TeleCard.REPOSITORY;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.card.TeleCard.ENTITY.Card;
import com.card.TeleCard.ENTITY.CardStatus;

public interface CardRepository extends JpaRepository<Card, Long> {

	List<Card> findByStatus(CardStatus status);

	List<Card> findByCategoryId(Long categoryId);

	List<Card> findByStatusAndCardNameContainingIgnoreCase(CardStatus status, String cardName);
}