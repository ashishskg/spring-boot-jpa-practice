package com.ashish.practice.concepts.c02_table_per_class_union;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class BillingDetailsUnion {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	private String owner;

	protected BillingDetailsUnion() {
	}

	protected BillingDetailsUnion(String owner) {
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
