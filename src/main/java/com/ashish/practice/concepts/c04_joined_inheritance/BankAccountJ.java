package com.ashish.practice.concepts.c04_joined_inheritance;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "c04_bank_account")
public class BankAccountJ extends BillingDetailsJ {
	private String account;
	private String bankName;

	protected BankAccountJ() {
	}

	public BankAccountJ(String owner, String account, String bankName) {
		super(owner);
		this.account = account;
		this.bankName = bankName;
	}
}
