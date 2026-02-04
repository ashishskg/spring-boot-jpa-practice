package com.ashish.practice.concepts.c05_element_collection_set;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C05ElementCollectionSetRunner implements ConceptRunner {
	private final ItemSetRepository repo;

	public C05ElementCollectionSetRunner(ItemSetRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c05";
	}

	@Override
	public String description() {
		return "@ElementCollection Set<String>";
	}

	@Override
	@Transactional
	public void run() {
		ItemSet item = new ItemSet("Item-Set");
		item.getTags().add("red");
		item.getTags().add("large");
		repo.save(item);

		System.out.println(repo.findAll());
	}
}
