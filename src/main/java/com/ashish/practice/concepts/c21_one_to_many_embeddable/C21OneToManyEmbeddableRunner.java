package com.ashish.practice.concepts.c21_one_to_many_embeddable;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C21OneToManyEmbeddableRunner implements ConceptRunner {
	private final Person21Repository repo;

	public C21OneToManyEmbeddableRunner(Person21Repository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c21";
	}

	@Override
	public String description() {
		return "One-to-many embeddable collection (@ElementCollection)";
	}

	@Override
	@Transactional
	public void run() {
		Person21 p = new Person21("Ashish");
		p.getPhones().add(new Phone21("home", "111"));
		p.getPhones().add(new Phone21("work", "222"));
		repo.save(p);

		System.out.println(repo.findAll());
	}
}
