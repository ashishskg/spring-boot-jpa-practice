package com.ashish.practice.concepts.c14_embeddable_map_key;

import jakarta.persistence.Embeddable;

@Embeddable
public class AttrKey {
	private String groupName;
	private String code;

	protected AttrKey() {
	}

	public AttrKey(String groupName, String code) {
		this.groupName = groupName;
		this.code = code;
	}

	@Override
	public String toString() {
		return "AttrKey[groupName=" + groupName + ", code=" + code + "]";
	}
}
