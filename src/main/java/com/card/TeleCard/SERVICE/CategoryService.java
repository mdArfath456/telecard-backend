package com.card.TeleCard.SERVICE;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.card.TeleCard.DTO.CATEGORY.CategoryRequest;
import com.card.TeleCard.DTO.CATEGORY.CategoryResponse;
import com.card.TeleCard.ENTITY.Category;
import com.card.TeleCard.REPOSITORY.CategoryRepository;

@Service
@Transactional
public class CategoryService {

	private final CategoryRepository categoryRepository;

	public CategoryService(CategoryRepository categoryRepository) {

		this.categoryRepository = categoryRepository;
	}

	// =====================================================
	// PUBLIC - ACTIVE CATEGORIES
	// =====================================================

	@Transactional(readOnly = true)
	public List<CategoryResponse> getActiveCategories() {

		return categoryRepository.findByActiveTrue().stream().map(this::convertToResponse).toList();
	}

	// =====================================================
	// ADMIN - ALL CATEGORIES
	// =====================================================

	@Transactional(readOnly = true)
	public List<CategoryResponse> getAllCategories() {

		return categoryRepository.findAll().stream().map(this::convertToResponse).toList();
	}

	// =====================================================
	// ADMIN - CREATE CATEGORY
	// =====================================================

	public CategoryResponse createCategory(CategoryRequest request) {

		if (categoryRepository.existsByNameIgnoreCase(request.getName().trim())) {

			throw new IllegalArgumentException("A category with this name already exists");
		}

		Category category = new Category();

		category.setName(request.getName().trim());
		category.setDescription(request.getDescription());
		category.setActive(true);

		return convertToResponse(categoryRepository.save(category));
	}

	// =====================================================
	// ADMIN - UPDATE CATEGORY
	// =====================================================

	public CategoryResponse updateCategory(Long id, CategoryRequest request) {

		Category category = findCategory(id);

		category.setName(request.getName().trim());
		category.setDescription(request.getDescription());

		return convertToResponse(categoryRepository.save(category));
	}

	// =====================================================
	// ADMIN - TOGGLE ACTIVE
	// =====================================================

	public CategoryResponse setActive(Long id, boolean active) {

		Category category = findCategory(id);

		category.setActive(active);

		return convertToResponse(categoryRepository.save(category));
	}

	// =====================================================
	// ADMIN - DELETE CATEGORY
	// =====================================================

	public void deleteCategory(Long id) {

		Category category = findCategory(id);

		categoryRepository.delete(category);
	}

	// =====================================================
	// FIND CATEGORY
	// =====================================================

	private Category findCategory(Long id) {

		return categoryRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Category not found with id: " + id));
	}

	// =====================================================
	// CONVERT
	// =====================================================

	private CategoryResponse convertToResponse(Category category) {

		return new CategoryResponse(category.getId(), category.getName(), category.getDescription(),
				category.isActive());
	}
}
