package com.ashish.practice.concepts.c13_embeddable_map;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C13EmbeddableMapRunner implements ConceptRunner {
	private final PersonAddressMapRepository repo;

	public C13EmbeddableMapRunner(PersonAddressMapRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c13";
	}

	@Override
	public String description() {
		return "Map<String, @Embeddable> with @ElementCollection";
	}

	@Override
	@Transactional
	public void run() {
		PersonAddressMap p = new PersonAddressMap("Ashish");
		p.getAddresses().put("home", new AddressEmb("Pune", "411001"));
		p.getAddresses().put("office", new AddressEmb("Bangalore", "560001"));
		repo.save(p);

		System.out.println(repo.findAll());
	}
}
