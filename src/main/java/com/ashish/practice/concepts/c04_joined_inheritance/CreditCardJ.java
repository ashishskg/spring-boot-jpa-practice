package com.ashish.practice.concepts.c04_joined_inheritance;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "c04_credit_card")
public class CreditCardJ extends BillingDetailsJ {
	private String cardNumber;
	private String expMonth;

	protected CreditCardJ() {
	}

	public CreditCardJ(String owner, String cardNumber, String expMonth) {
		super(owner);
		this.cardNumber = cardNumber;
		this.expMonth = expMonth;
	}
}
