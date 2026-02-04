package com.ashish.practice.concepts.c07_element_collection_list;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C07ElementCollectionListRunner implements ConceptRunner {
	private final ItemListRepository repo;

	public C07ElementCollectionListRunner(ItemListRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c07";
	}

	@Override
	public String description() {
		return "@ElementCollection List<String> with @OrderColumn";
	}

	@Override
	@Transactional
	public void run() {
		ItemList item = new ItemList("Item-List");
		item.getLines().add("line-1");
		item.getLines().add("line-2");
		repo.save(item);

		System.out.println(repo.findAll());
	}
}
