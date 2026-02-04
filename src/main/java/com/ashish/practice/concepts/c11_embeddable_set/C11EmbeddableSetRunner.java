package com.ashish.practice.concepts.c11_embeddable_set;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C11EmbeddableSetRunner implements ConceptRunner {
	private final ItemEmbSetRepository repo;

	public C11EmbeddableSetRunner(ItemEmbSetRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c11";
	}

	@Override
	public String description() {
		return "Set<@Embeddable> with @ElementCollection";
	}

	@Override
	@Transactional
	public void run() {
		ItemEmbSet item = new ItemEmbSet("Item-Emb-Set");
		item.getImages().add(new ImageEmb("Foo", "foo.jpg", 40, 20));
		item.getImages().add(new ImageEmb("Boo", "boo.jpg", 70, 30));
		repo.save(item);

		System.out.println(repo.findAll());
	}
}
