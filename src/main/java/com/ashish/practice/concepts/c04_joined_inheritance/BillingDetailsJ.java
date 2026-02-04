package com.ashish.practice.concepts.c04_joined_inheritance;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name = "c04_billing_details")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class BillingDetailsJ {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String owner;

	protected BillingDetailsJ() {
	}

	protected BillingDetailsJ(String owner) {
		this.owner = owner;
	}

	public Long getId() {
		return id;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}
}
