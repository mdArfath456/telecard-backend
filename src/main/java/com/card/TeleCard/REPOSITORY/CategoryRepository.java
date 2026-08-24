package com.card.TeleCard.REPOSITORY;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.card.TeleCard.ENTITY.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

	List<Category> findByActiveTrue();

	boolean existsByNameIgnoreCase(String name);
}
