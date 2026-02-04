package com.ashish.practice.concepts.c15_one_to_one_shared_pk;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C15OneToOneSharedPkRunner implements ConceptRunner {
	private final Person15Repository personRepo;
	private final PersonProfile15Repository profileRepo;

	public C15OneToOneSharedPkRunner(Person15Repository personRepo, PersonProfile15Repository profileRepo) {
		this.personRepo = personRepo;
		this.profileRepo = profileRepo;
	}

	@Override
	public String id() {
		return "c15";
	}

	@Override
	public String description() {
		return "One-to-one shared primary key (@MapsId)";
	}

	@Override
	@Transactional
	public void run() {
		Person15 p = personRepo.save(new Person15("Ashish"));
		profileRepo.save(new PersonProfile15(p, "ashish@example.com"));

		System.out.println(personRepo.findAll());
		System.out.println(profileRepo.findAll());
	}
}
