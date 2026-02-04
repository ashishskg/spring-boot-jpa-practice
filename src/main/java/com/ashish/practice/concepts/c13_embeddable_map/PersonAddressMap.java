package com.ashish.practice.concepts.c13_embeddable_map;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "c13_person")
public class PersonAddressMap {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@ElementCollection
	@CollectionTable(name = "c13_person_addresses", joinColumns = @JoinColumn(name = "person_id"))
	@MapKeyColumn(name = "addr_type")
	private Map<String, AddressEmb> addresses = new HashMap<>();

	protected PersonAddressMap() {
	}

	public PersonAddressMap(String name) {
		this.name = name;
	}

	public Map<String, AddressEmb> getAddresses() {
		return addresses;
	}

	@Override
	public String toString() {
		return "PersonAddressMap[id=" + id + ", name=" + name + ", addresses=" + addresses + "]";
	}
}
