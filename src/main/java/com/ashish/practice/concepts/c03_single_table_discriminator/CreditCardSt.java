package com.ashish.practice.concepts.c03_single_table_discriminator;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("CC")
public class CreditCardSt extends BillingDetailsSt {
	private String cardNumber;
	private String expMonth;

	protected CreditCardSt() {
	}

	public CreditCardSt(String owner, String cardNumber, String expMonth) {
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
