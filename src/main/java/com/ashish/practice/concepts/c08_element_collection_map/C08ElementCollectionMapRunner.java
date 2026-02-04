package com.ashish.practice.concepts.c08_element_collection_map;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C08ElementCollectionMapRunner implements ConceptRunner {
	private final ItemMapRepository repo;

	public C08ElementCollectionMapRunner(ItemMapRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c08";
	}

	@Override
	public String description() {
		return "@ElementCollection Map<String,String>";
	}

	@Override
	@Transactional
	public void run() {
		ItemMap item = new ItemMap("Item-Map");
		item.getAttributes().put("color", "red");
		item.getAttributes().put("size", "L");
		repo.save(item);

		System.out.println(repo.findAll());
	}
}
