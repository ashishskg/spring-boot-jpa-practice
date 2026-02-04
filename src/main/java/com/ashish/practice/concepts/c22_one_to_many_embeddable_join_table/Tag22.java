package com.ashish.practice.concepts.c22_one_to_many_embeddable_join_table;

import jakarta.persistence.Embeddable;

@Embeddable
public class Tag22 {
	private String keyName;
	private String value;

	protected Tag22() {
	}

	public Tag22(String keyName, String value) {
		this.keyName = keyName;
		this.value = value;
	}

	@Override
	public String toString() {
		return "Tag22[key=" + keyName + ", value=" + value + "]";
	}
}
