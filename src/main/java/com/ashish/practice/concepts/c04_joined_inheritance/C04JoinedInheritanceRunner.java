package com.ashish.practice.concepts.c04_joined_inheritance;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C04JoinedInheritanceRunner implements ConceptRunner {
	private final BillingDetailsJRepository repo;

	public C04JoinedInheritanceRunner(BillingDetailsJRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c04";
	}

	@Override
	public String description() {
		return "JOINED inheritance strategy";
	}

	@Override
	@Transactional
	public void run() {
		repo.save(new BankAccountJ("Ashish", "123", "PNB"));
		repo.save(new CreditCardJ("Ashish", "123456789", "04/10/2019"));

		List<BillingDetailsJ> all = repo.findAll();
		System.out.println(all);
	}
}
