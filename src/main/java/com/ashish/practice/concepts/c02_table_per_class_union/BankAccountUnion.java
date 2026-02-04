package com.ashish.practice.concepts.c02_table_per_class_union;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "c02_bank_account")
public class BankAccountUnion extends BillingDetailsUnion {
	private String account;
	private String bankName;

	protected BankAccountUnion() {
	}

	public BankAccountUnion(String owner, String account, String bankName) {
		super(owner);
		this.account = account;
		this.bankName = bankName;
	}

	public String getAccount() {
		return account;
	}

	public String getBankName() {
		return bankName;
	}
}
