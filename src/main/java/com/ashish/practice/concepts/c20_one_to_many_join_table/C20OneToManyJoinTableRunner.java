package com.ashish.practice.concepts.c20_one_to_many_join_table;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C20OneToManyJoinTableRunner implements ConceptRunner {
	private final Parent20Repository repo;

	public C20OneToManyJoinTableRunner(Parent20Repository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c20";
	}

	@Override
	public String description() {
		return "One-to-many using join table";
	}

	@Override
	@Transactional
	public void run() {
		Parent20 p = new Parent20("Parent");
		p.getChildren().add(new Child20("Child-1"));
		p.getChildren().add(new Child20("Child-2"));
		repo.save(p);

		System.out.println(repo.findAll());
	}
}
