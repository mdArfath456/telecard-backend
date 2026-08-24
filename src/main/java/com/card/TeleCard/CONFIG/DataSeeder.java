package com.card.TeleCard.CONFIG;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.card.TeleCard.ENTITY.Category;
import com.card.TeleCard.ENTITY.Role;
import com.card.TeleCard.ENTITY.User;
import com.card.TeleCard.REPOSITORY.CategoryRepository;
import com.card.TeleCard.REPOSITORY.UserRepository;

@Component
public class DataSeeder implements CommandLineRunner {

	private final UserRepository userRepository;

	private final CategoryRepository categoryRepository;

	public DataSeeder(UserRepository userRepository, CategoryRepository categoryRepository) {
		this.userRepository = userRepository;
		this.categoryRepository = categoryRepository;
	}

	@Override
	public void run(String... args) {

		seedAdmin();
		seedCategories();
	}

	private void seedAdmin() {

		String adminEmail = "admin@telecard.com";

		if (userRepository.existsByEmail(adminEmail)) {
			return;
		}

		User admin = new User();

		admin.setName("TeleCard Admin");
		admin.setEmail(adminEmail);
		admin.setPhone("9000000000");
		admin.setPassword("Admin@12345");
		admin.setRole(Role.ADMIN);
		admin.setEnabled(true);

		userRepository.save(admin);

		System.out.println("TeleCard admin account created");
	}

	// =====================================================
	// SEED STARTER CATEGORIES ONLY - NO SAMPLE CARDS.
	// Cards are added by the admin through the admin panel.
	// =====================================================

	private void seedCategories() {

		if (categoryRepository.count() > 0) {
			return;
		}

		Category creditCards = new Category();
		creditCards.setName("Credit Cards");
		creditCards.setDescription("Credit cards across reward, cashback and travel categories");
		creditCards.setActive(true);
		categoryRepository.save(creditCards);

		Category debitCards = new Category();
		debitCards.setName("Debit Cards");
		debitCards.setDescription("Debit cards linked to savings accounts");
		debitCards.setActive(true);
		categoryRepository.save(debitCards);

		Category businessCards = new Category();
		businessCards.setName("Business Cards");
		businessCards.setDescription("Cards designed for business and corporate spending");
		businessCards.setActive(true);
		categoryRepository.save(businessCards);

		System.out.println("Seeded starter categories - add cards from the admin panel");
	}
}
