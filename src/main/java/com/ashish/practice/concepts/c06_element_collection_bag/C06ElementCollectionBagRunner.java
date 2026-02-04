package com.ashish.practice.concepts.c06_element_collection_bag;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C06ElementCollectionBagRunner implements ConceptRunner {
	private final ItemBagRepository repo;

	public C06ElementCollectionBagRunner(ItemBagRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c06";
	}

	@Override
	public String description() {
		return "Bag-like collection (List<String> + @OrderColumn)";
	}

	@Override
	@Transactional
	public void run() {
		ItemBag item = new ItemBag("Item-Bag");
		item.getImages().add("a.jpg");
		item.getImages().add("b.jpg");
		repo.save(item);

		System.out.println(repo.findAll());
	}
}
