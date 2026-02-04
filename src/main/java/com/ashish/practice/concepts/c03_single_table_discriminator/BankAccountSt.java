package com.ashish.practice.concepts.c03_single_table_discriminator;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("BA")
public class BankAccountSt extends BillingDetailsSt {
	private String account;
	private String bankName;

	protected BankAccountSt() {
	}

	public BankAccountSt(String owner, String account, String bankName) {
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
