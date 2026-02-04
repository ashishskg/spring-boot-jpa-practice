package com.ashish.practice.concepts.c13_embeddable_map;

import jakarta.persistence.Embeddable;

@Embeddable
public class AddressEmb {
	private String city;
	private String zip;

	protected AddressEmb() {
	}

	public AddressEmb(String city, String zip) {
		this.city = city;
		this.zip = zip;
	}

	@Override
	public String toString() {
		return "AddressEmb[city=" + city + ", zip=" + zip + "]";
	}
}
