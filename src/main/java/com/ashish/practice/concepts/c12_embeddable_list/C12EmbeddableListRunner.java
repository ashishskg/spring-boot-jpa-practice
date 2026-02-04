package com.ashish.practice.concepts.c12_embeddable_list;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C12EmbeddableListRunner implements ConceptRunner {
	private final ItemEmbListRepository repo;

	public C12EmbeddableListRunner(ItemEmbListRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c12";
	}

	@Override
	public String description() {
		return "List<@Embeddable> with @OrderColumn";
	}

	@Override
	@Transactional
	public void run() {
		ItemEmbList item = new ItemEmbList("Item-Emb-List");
		item.getImages().add(new ImageEmbL("Foo", "foo.jpg"));
		item.getImages().add(new ImageEmbL("Boo", "boo.jpg"));
		repo.save(item);

		System.out.println(repo.findAll());
	}
}
