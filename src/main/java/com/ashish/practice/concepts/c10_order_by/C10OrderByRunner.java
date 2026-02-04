package com.ashish.practice.concepts.c10_order_by;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C10OrderByRunner implements ConceptRunner {
	private final ItemOrderByRepository repo;

	public C10OrderByRunner(ItemOrderByRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c10";
	}

	@Override
	public String description() {
		return "Ordered element collection (List<String> + @OrderColumn)";
	}

	@Override
	@Transactional
	public void run() {
		ItemOrderBy item = new ItemOrderBy("Item-OrderBy");
		item.getValues().add("b");
		item.getValues().add("a");
		item.getValues().add("c");
		repo.save(item);

		System.out.println(repo.findAll());
	}
}
