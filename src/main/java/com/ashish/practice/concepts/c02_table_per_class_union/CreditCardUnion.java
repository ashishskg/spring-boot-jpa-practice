package com.ashish.practice.concepts.c02_table_per_class_union;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "c02_credit_card")
public class CreditCardUnion extends BillingDetailsUnion {
	private String cardNumber;
	private String expMonth;

	protected CreditCardUnion() {
	}

	public CreditCardUnion(String owner, String cardNumber, String expMonth) {
		super(owner);
		this.cardNumber = cardNumber;
		this.expMonth = expMonth;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public String getExpMonth() {
		return expMonth;
	}
}
