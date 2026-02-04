package com.ashish.practice.concepts.c22_one_to_many_embeddable_join_table;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C22EmbeddableJoinTableRunner implements ConceptRunner {
	private final Post22Repository repo;

	public C22EmbeddableJoinTableRunner(Post22Repository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c22";
	}

	@Override
	public String description() {
		return "Embeddable collection table with @OrderColumn";
	}

	@Override
	@Transactional
	public void run() {
		Post22 p = new Post22("Hello");
		p.getTags().add(new Tag22("topic", "jpa"));
		p.getTags().add(new Tag22("level", "basic"));
		repo.save(p);

		System.out.println(repo.findAll());
	}
}
