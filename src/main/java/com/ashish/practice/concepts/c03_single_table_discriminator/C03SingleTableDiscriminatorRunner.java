package com.ashish.practice.concepts.c03_single_table_discriminator;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ashish.practice.concepts.ConceptRunner;

@Component
public class C03SingleTableDiscriminatorRunner implements ConceptRunner {
	private final BillingDetailsStRepository repo;

	public C03SingleTableDiscriminatorRunner(BillingDetailsStRepository repo) {
		this.repo = repo;
	}

	@Override
	public String id() {
		return "c03";
	}

	@Override
	public String description() {
		return "SINGLE_TABLE inheritance with discriminator";
	}

	@Override
	@Transactional
	public void run() {
		repo.save(new BankAccountSt("Ashish", "123", "PNB"));
		repo.save(new CreditCardSt("Ashish", "123456789", "04/10/2019"));

		List<BillingDetailsSt> all = repo.findAll();
		System.out.println(all);
	}
}
