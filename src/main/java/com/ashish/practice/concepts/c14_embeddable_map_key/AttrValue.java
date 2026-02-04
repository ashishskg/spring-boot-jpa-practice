package com.ashish.practice.concepts.c14_embeddable_map_key;

import jakarta.persistence.Embeddable;

@Embeddable
public class AttrValue {
	private String value;
	private String unit;

	protected AttrValue() {
	}

	public AttrValue(String value, String unit) {
		this.value = value;
		this.unit = unit;
	}

	@Override
	public String toString() {
		return "AttrValue[value=" + value + ", unit=" + unit + "]";
	}
}
