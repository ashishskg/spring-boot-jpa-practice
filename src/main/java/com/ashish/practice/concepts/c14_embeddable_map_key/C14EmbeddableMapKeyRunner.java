package com.ashish.practice.concepts.c14_embeddable_map_key;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C14EmbeddableMapKeyRunner implements ConceptRunner {
	private final ProductAttrMapRepository repo;

	public C14EmbeddableMapKeyRunner(ProductAttrMapRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c14";
	}

	@Override
	public String description() {
		return "Map<@EmbeddableKey, @EmbeddableValue> with @ElementCollection";
	}

	@Override
	@Transactional
	public void run() {
		ProductAttrMap p = new ProductAttrMap("Phone");
		p.getAttributes().put(new AttrKey("spec", "ram"), new AttrValue("8", "GB"));
		p.getAttributes().put(new AttrKey("spec", "storage"), new AttrValue("128", "GB"));
		repo.save(p);

		System.out.println(repo.findAll());
	}
}
