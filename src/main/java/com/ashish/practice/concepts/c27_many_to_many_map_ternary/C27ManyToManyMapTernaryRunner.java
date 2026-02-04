package com.ashish.practice.concepts.c27_many_to_many_map_ternary;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C27ManyToManyMapTernaryRunner implements ConceptRunner {
	private final Category27Repository repo;

	public C27ManyToManyMapTernaryRunner(Category27Repository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c27";
	}

	@Override
	public String description() {
		return "Many-to-many Map-based ternary";
	}

	@Override
	@Transactional
	public void run() {
		Category27 c = new Category27("News");
		c.getItemAddedBy().put(new Item27("Item-1"), new User27("ashish"));
		c.getItemAddedBy().put(new Item27("Item-2"), new User27("john"));
		repo.save(c);

		System.out.println(repo.findAll());
	}
}
