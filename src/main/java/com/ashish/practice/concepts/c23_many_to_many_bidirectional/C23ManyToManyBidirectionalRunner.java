package com.ashish.practice.concepts.c23_many_to_many_bidirectional;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C23ManyToManyBidirectionalRunner implements ConceptRunner {
	private final Category23Repository repo;

	public C23ManyToManyBidirectionalRunner(Category23Repository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c23";
	}

	@Override
	public String description() {
		return "Many-to-many bidirectional";
	}

	@Override
	@Transactional
	public void run() {
		Category23 c = new Category23("Books");
		c.getItems().add(new Item23("Hibernate Tips"));
		c.getItems().add(new Item23("Spring Data"));
		repo.save(c);

		System.out.println(repo.findAll());
	}
}
