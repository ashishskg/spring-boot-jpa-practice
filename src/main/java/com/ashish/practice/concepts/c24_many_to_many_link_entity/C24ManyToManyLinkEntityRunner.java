package com.ashish.practice.concepts.c24_many_to_many_link_entity;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C24ManyToManyLinkEntityRunner implements ConceptRunner {
	private final Category24Repository categoryRepo;
	private final Item24Repository itemRepo;
	private final CategorizedItem24Repository linkRepo;

	public C24ManyToManyLinkEntityRunner(Category24Repository categoryRepo, Item24Repository itemRepo,
			CategorizedItem24Repository linkRepo) {
		this.categoryRepo = categoryRepo;
		this.itemRepo = itemRepo;
		this.linkRepo = linkRepo;
	}

	@Override
	public String id() {
		return "c24";
	}

	@Override
	public String description() {
		return "Many-to-many using link entity (composite key)";
	}

	@Override
	@Transactional
	public void run() {
		Category24 c = categoryRepo.save(new Category24("Category"));
		Item24 i = itemRepo.save(new Item24("Item"));

		linkRepo.save(new CategorizedItem24("ashish", c, i));

		System.out.println(categoryRepo.findAll());
		System.out.println(linkRepo.findAll());
	}
}
