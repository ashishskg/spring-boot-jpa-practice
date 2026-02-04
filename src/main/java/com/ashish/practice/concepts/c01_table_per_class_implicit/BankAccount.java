package com.ashish.practice.concepts.c01_table_per_class_implicit;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "c01_bank_account")
public class BankAccount extends BillingDetails {
	private String account;
	private String bankName;

	protected BankAccount() {
	}

	public BankAccount(String owner, String account, String bankName) {
		super(owner);
		this.account = account;
		this.bankName = bankName;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
}
