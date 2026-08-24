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
import org.springframework.web.bind.annotation.RestController;

import com.card.TeleCard.DTO.CATEGORY.CategoryRequest;
import com.card.TeleCard.DTO.CATEGORY.CategoryResponse;
import com.card.TeleCard.SERVICE.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {

		this.categoryService = categoryService;
	}

	// =====================================================
	// PUBLIC - ACTIVE CATEGORIES
	// =====================================================

	@GetMapping
	public ResponseEntity<List<CategoryResponse>> getActiveCategories() {

		return ResponseEntity.ok(categoryService.getActiveCategories());
	}

	// =====================================================
	// ADMIN - ALL CATEGORIES
	// =====================================================

	@GetMapping("/admin/all")
	public ResponseEntity<List<CategoryResponse>> getAllCategories() {

		return ResponseEntity.ok(categoryService.getAllCategories());
	}

	// =====================================================
	// ADMIN - CREATE
	// =====================================================

	@PostMapping("/admin")
	public ResponseEntity<CategoryResponse> createCategory(@Valid @RequestBody CategoryRequest request) {

		return ResponseEntity.ok(categoryService.createCategory(request));
	}

	// =====================================================
	// ADMIN - UPDATE
	// =====================================================

	@PutMapping("/admin/{id}")
	public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long id,
			@Valid @RequestBody CategoryRequest request) {

		return ResponseEntity.ok(categoryService.updateCategory(id, request));
	}

	// =====================================================
	// ADMIN - ACTIVATE / DEACTIVATE
	// =====================================================

	@PutMapping("/admin/{id}/activate")
	public ResponseEntity<CategoryResponse> activate(@PathVariable Long id) {

		return ResponseEntity.ok(categoryService.setActive(id, true));
	}

	@PutMapping("/admin/{id}/deactivate")
	public ResponseEntity<CategoryResponse> deactivate(@PathVariable Long id) {

		return ResponseEntity.ok(categoryService.setActive(id, false));
	}

	// =====================================================
	// ADMIN - DELETE
	// =====================================================

	@DeleteMapping("/admin/{id}")
	public ResponseEntity<?> deleteCategory(@PathVariable Long id) {

		categoryService.deleteCategory(id);

		return ResponseEntity.ok(new MessageResponse(true, "Category deleted successfully"));
	}

	private record MessageResponse(boolean success, String message) {
	}
}
