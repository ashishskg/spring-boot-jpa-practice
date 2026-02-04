package com.ashish.practice.concepts.c16_one_to_one_pk_join_column;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C16OneToOnePkJoinColumnRunner implements ConceptRunner {
	private final Person16Repository personRepo;
	private final PersonPassport16Repository passportRepo;

	public C16OneToOnePkJoinColumnRunner(Person16Repository personRepo, PersonPassport16Repository passportRepo) {
		this.personRepo = personRepo;
		this.passportRepo = passportRepo;
	}

	@Override
	public String id() {
		return "c16";
	}

	@Override
	public String description() {
		return "One-to-one with PK join column (shared id)";
	}

	@Override
	@Transactional
	public void run() {
		Person16 p = personRepo.save(new Person16("Ashish"));
		passportRepo.save(new PersonPassport16(p, "P-12345"));

		System.out.println(personRepo.findAll());
		System.out.println(passportRepo.findAll());
	}
}
