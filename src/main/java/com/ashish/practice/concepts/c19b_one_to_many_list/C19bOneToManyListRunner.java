package com.ashish.practice.concepts.c19b_one_to_many_list;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C19bOneToManyListRunner implements ConceptRunner {
	private final Order19bRepository repo;

	public C19bOneToManyListRunner(Order19bRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c19b";
	}

	@Override
	public String description() {
		return "One-to-many List with @OrderColumn";
	}

	@Override
	@Transactional
	public void run() {
		Order19b o = new Order19b("Ashish");
		o.addLine("SKU-1", 2);
		o.addLine("SKU-2", 1);
		repo.save(o);

		System.out.println(repo.findAll());
	}
}
