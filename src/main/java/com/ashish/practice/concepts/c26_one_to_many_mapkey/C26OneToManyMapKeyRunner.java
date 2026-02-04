package com.ashish.practice.concepts.c26_one_to_many_mapkey;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C26OneToManyMapKeyRunner implements ConceptRunner {
	private final Department26Repository repo;

	public C26OneToManyMapKeyRunner(Department26Repository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c26";
	}

	@Override
	public String description() {
		return "One-to-many MapKey mapping";
	}

	@Override
	@Transactional
	public void run() {
		Department26 d = new Department26("IT");
		d.addEmployee(new Employee26("E1", "Ashish"));
		d.addEmployee(new Employee26("E2", "John"));
		repo.save(d);

		System.out.println(repo.findAll());
	}
}
