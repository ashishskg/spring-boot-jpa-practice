package com.ashish.practice.concepts.c01_table_per_class_implicit;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "c01_credit_card")
public class CreditCard extends BillingDetails {
	private String cardNumber;
	private String expMonth;

	protected CreditCard() {
	}

	public CreditCard(String owner, String cardNumber, String expMonth) {
		super(owner);
		this.cardNumber = cardNumber;
		this.expMonth = expMonth;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public String getExpMonth() {
		return expMonth;
	}

	public void setExpMonth(String expMonth) {
		this.expMonth = expMonth;
	}
}
