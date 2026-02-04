package com.ashish.practice.concepts.c25_many_to_many_ternary;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C25ManyToManyTernaryRunner implements ConceptRunner {
	private final Category25Repository categoryRepo;
	private final Item25Repository itemRepo;
	private final User25Repository userRepo;

	public C25ManyToManyTernaryRunner(Category25Repository categoryRepo, Item25Repository itemRepo,
			User25Repository userRepo) {
		this.categoryRepo = categoryRepo;
		this.itemRepo = itemRepo;
		this.userRepo = userRepo;
	}

	@Override
	public String id() {
		return "c25";
	}

	@Override
	public String description() {
		return "Many-to-many ternary using element collection";
	}

	@Override
	@Transactional
	public void run() {
		Item25 i1 = itemRepo.save(new Item25("Item-1"));
		User25 u1 = userRepo.save(new User25("ashish"));

		Category25 c = new Category25("Category");
		c.getCategorizedItems().add(new CategorizedItem25(u1, i1));
		categoryRepo.save(c);

		System.out.println(categoryRepo.findAll());
	}
}
