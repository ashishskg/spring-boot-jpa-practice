package com.ashish.practice.concepts.c01_table_per_class_implicit;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C01TablePerClassImplicitRunner implements ConceptRunner {
	private final BillingDetailsRepository repo;

	public C01TablePerClassImplicitRunner(BillingDetailsRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c01";
	}

	@Override
	public String description() {
		return "TABLE_PER_CLASS inheritance (implicit polymorphism)";
	}

	@Override
	@Transactional
	public void run() {
		repo.save(new BankAccount("Ashish", "123", "PNB"));
		repo.save(new CreditCard("Ashish", "123456789", "04/10/2019"));

		List<BillingDetails> all = repo.findAll();
		System.out.println(all);
	}
}
