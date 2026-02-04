package com.ashish.practice.concepts.c02_table_per_class_union;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C02TablePerClassUnionRunner implements ConceptRunner {
	private final BillingDetailsUnionRepository repo;

	public C02TablePerClassUnionRunner(BillingDetailsUnionRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c02";
	}

	@Override
	public String description() {
		return "TABLE_PER_CLASS inheritance (UNION polymorphism query)";
	}

	@Override
	@Transactional
	public void run() {
		repo.save(new BankAccountUnion("Ashish", "123", "PNB"));
		repo.save(new CreditCardUnion("Ashish", "123456789", "04/10/2019"));

		List<BillingDetailsUnion> all = repo.findAll();
		System.out.println(all);
	}
}
