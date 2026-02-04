package com.ashish.practice.concepts.c21_one_to_many_embeddable;

import jakarta.persistence.Embeddable;

@Embeddable
public class Phone21 {
	private String label;
	private String number;

	protected Phone21() {
	}

	public Phone21(String label, String number) {
		this.label = label;
		this.number = number;
	}

	@Override
	public String toString() {
		return "Phone21[label=" + label + ", number=" + number + "]";
	}
}
