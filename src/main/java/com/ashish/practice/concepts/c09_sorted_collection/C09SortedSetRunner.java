package com.ashish.practice.concepts.c09_sorted_collection;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C09SortedSetRunner implements ConceptRunner {
	private final ItemSortedSetRepository repo;

	public C09SortedSetRunner(ItemSortedSetRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c09";
	}

	@Override
	public String description() {
		return "SortedSet element collection (TreeSet)";
	}

	@Override
	@Transactional
	public void run() {
		ItemSortedSet item = new ItemSortedSet("Item-SortedSet");
		item.getValues().add("b");
		item.getValues().add("a");
		item.getValues().add("c");
		repo.save(item);

		System.out.println(repo.findAll());
	}
}
