package com.ashish.practice.concepts.c19a_one_to_many_bag;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C19aOneToManyBagRunner implements ConceptRunner {
	private final Order19aRepository repo;

	public C19aOneToManyBagRunner(Order19aRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c19a";
	}

	@Override
	public String description() {
		return "One-to-many bag-like (List without @OrderColumn)";
	}

	@Override
	@Transactional
	public void run() {
		Order19a o = new Order19a("Ashish");
		o.addLine("SKU-1", 2);
		o.addLine("SKU-2", 1);
		repo.save(o);

		System.out.println(repo.findAll());
	}
}
